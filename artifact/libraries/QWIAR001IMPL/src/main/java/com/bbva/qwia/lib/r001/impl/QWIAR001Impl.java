package com.bbva.qwia.lib.r001.impl;

import com.bbva.apx.exception.db.DuplicateKeyException;
import com.bbva.apx.exception.db.IncorrectResultSizeException;
import com.bbva.apx.exception.db.NoResultException;
import com.bbva.qwia.dto.customer.CustomerDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;

public class QWIAR001Impl extends QWIAR001Abstract {

	private static final Logger LOGGER = LoggerFactory.getLogger(QWIAR001Impl.class);

	private static final String INCORRECT_FIELD = "QWAI00841001";
	private static final String ERROR_SQL = "QWAI00841002";
	private static final String DUPLICATE_CUSTOMER_ID = "QWAI00841003";
	private static final String DUPLICATE_DOCUMENT = "QWAI00841004";

	@Override
	public CustomerDTO executeInsert(CustomerDTO customerDTO, String userCode, String entity) {
		if (fieldValidator(customerDTO)){
			customerDTO.setCustomerId(getCustomerId());
			Map<String, Object> customerMap = customerDtoToMap(customerDTO, userCode, entity);
			try{
				this.jdbcUtils.update("customer.insert", customerMap);

			} catch (DuplicateKeyException ex) {
				LOGGER.error("ERROR: Customer in DB {}", "customer.insert");
				this.addAdvice(DUPLICATE_CUSTOMER_ID);
			}
		}
		return customerDTO;
	}

	private String getCustomerId() {
		String customerId = this.jdbcUtils.queryForString("customer.select.id.max");
		return customerId == null ? "1" : Long.toString(Long.parseLong(customerId) + 1);
	}

	@Override
	public CustomerDTO executeUpdate(CustomerDTO customerDTO, String userCode, String entity) {
		if (validateCustomerId(customerDTO.getCustomerId()) && fieldValidator(customerDTO)){
			Map<String, Object> customerMap = customerDtoToMap(customerDTO, userCode, entity);
			int updatedRows = this.jdbcUtils.update("customer.update", customerMap);
			checkUpdated("customer.update", updatedRows);
		}
		return customerDTO;
	}

	@Override
	public void executeDelete(String customerId) {
		if (validateCustomerId(customerId)){
			int updatedRows = this.jdbcUtils.update("customer.delete", customerId);
			checkUpdated("customer.delete", updatedRows);
		}
	}

	@Override
	public List<CustomerDTO> executeFindById(String customerId) {
		List<CustomerDTO> list = new ArrayList<>();
		CustomerDTO customerDTO = null;
		if (validateCustomerId(customerId)){
			Map<String, Object> mapQuery = new HashMap<>();
			mapQuery.put("customerId", customerId);
			customerDTO = getCustomerDTOFromJDBC("customer.select.by.id", mapQuery);
			list.add(customerDTO);
		}
		return list;
	}

	@Override
	public List<CustomerDTO> executeFindByDocument(String documentType, String documentNumber) {
		List<CustomerDTO> listDTO = new ArrayList<>();
		if (StringUtils.isBlank(documentType) || StringUtils.isBlank(documentNumber)){
			this.addAdvice("QWAI00000001");

		} else {
			CustomerDTO customerDTO = null;
			String type = this.applicationConfigurationService.getDefaultProperty("type.find", "hardcode");
			LOGGER.error("type.find {}", type);

			switch (type){
				case "jdbc":
					String documentCode = qwiaR002.executeDocumentGetCode(documentType);
					customerDTO = this.getCustomerDTOFromJDBC("customer.select.by.document", getMapParamsByDocumentJdbc(documentCode, documentNumber));
					break;

				case "intapiconnector":
					customerDTO = this.getCustomerDTOFromApi(documentType, documentNumber);
					break;

				case "intback":
					customerDTO = this.getCustomerDTOFromBackEnd(documentType, documentNumber);
					break;

				default:
					customerDTO = this.getCustomerDTOHardCode(documentType, documentNumber);
			}
			if (customerDTO != null){
				listDTO.add(customerDTO);
			}
		}
		return listDTO;
	}

	private Map<String, Object> getMapParamsApi(String documentType, String documentNumber){
		Map<String, Object> mapParams = new HashMap<>();
		mapParams.put("documentType", documentType);
		mapParams.put("documentNumber", documentNumber);
		return mapParams;
	}

	@Override
	public List<CustomerDTO> executeFindAll() {
		List<Map<String, Object>> customerDtoListMap = this.jdbcUtils.queryForList("customer.select.all");
		List<CustomerDTO> customerDTOList = new ArrayList<>();
		for (Map<String, Object> customerMap : customerDtoListMap){
			customerDTOList.add(mapperMapToCustomerDTO(customerMap));
		}
		return customerDTOList;
	}

	private boolean validateCustomerId(String customerId) {
		boolean result = false;
		if (StringUtils.isEmpty(customerId)){
			this.addAdvice(INCORRECT_FIELD, "customerId");
		}else{
			result = true;
		}
		return result;
	}

	private boolean fieldValidator(CustomerDTO customerDTO) {
		boolean result = false;
		String documentCode = qwiaR002.executeDocumentGetCode(customerDTO.getDocumentType());

		if (StringUtils.isEmpty(documentCode)){
			this.addAdvice(INCORRECT_FIELD, "documentType");

		}else {
			if (customerDTO.getCustomerId() == null){
				Map<String, Object> mapQuery = getMapParamsByDocumentJdbc(documentCode, customerDTO.getDocumentNumber());
				CustomerDTO customerDTOByDocument = getCustomerDTOFromJDBC("customer.select.by.document", mapQuery);

				if (customerDTOByDocument != null){
					this.addAdvice(DUPLICATE_DOCUMENT, "documentType and documentNumber");
				} else {
					result = true;
				}

			}else {
				result = true;
			}
		}

		return result;
	}

	private Map<String, Object> getMapParamsByDocumentJdbc(String documentCode, String documentNumber) {
		Map<String, Object> mapParams = new HashMap<>();
		mapParams.put("documentCode", documentCode);
		mapParams.put("documentNumber", documentNumber);
		return mapParams;
	}

	private void checkUpdated(String sqlQueryCode, int updatedRows) {
		if (updatedRows == 1){
			LOGGER.info("Customer - Operation completed correctly - sqlQueryCode: {}", sqlQueryCode);
		}else {
			LOGGER.error("Error: Customer in DB: {}", sqlQueryCode);
			this.addAdvice(ERROR_SQL);
		}
	}

	private Map<String, Object> customerDtoToMap(CustomerDTO dto, String user, String entity) {
		Map<String, Object> map = new HashMap<>();
		map.put("customerId", dto.getCustomerId());
		map.put("firstName", dto.getFirstName());
		map.put("lastName", dto.getLastName());
		map.put("birthDate", dto.getBirthDate());
		map.put("nationality", dto.getNationality());
		map.put("documentCode", qwiaR002.executeDocumentGetCode(dto.getDocumentType()));
		map.put("documentNumber", dto.getDocumentNumber());
		map.put("phoneNumber", dto.getPhoneNumber());
		map.put("email", dto.getEmail());
		map.put("audUser", user);
		map.put("codBranch", entity);
		map.put("audDate", new Date());
		return map;
	}

	private CustomerDTO getCustomerDTOFromJDBC(String sqlQueryCode, Map<String, Object> mapParams) {
		LOGGER.info("getCustomerDTOFromJDBC: mapQuery= {}", mapParams);
		CustomerDTO customerDTO = null;
		Map<String, Object> mapCustomerDTO;
		
		try {
			mapCustomerDTO = this.jdbcUtils.queryForMap(sqlQueryCode, mapParams);
			customerDTO = mapperMapToCustomerDTO(mapCustomerDTO);
			
		}catch (IncorrectResultSizeException ex){
			LOGGER.error(ex.toString());
			this.addAdvice(ERROR_SQL);
			
		}catch (NoResultException ex){
			LOGGER.error(ex.toString());
		}
		return customerDTO;
	}

	private CustomerDTO getCustomerDTOFromApi(String documentType, String documentNumber){
		ResponseEntity<CustomerDTO> customerDTOEntity = this.internalApiConnector.getForEntity(
				"customer",
				CustomerDTO.class,
				getMapParamsApi(documentType, documentNumber)
		);

		return customerDTOEntity.getBody();
	}

	private CustomerDTO mapperMapToCustomerDTO(Map<String, Object> mapCustomerDTO) {
		CustomerDTO customerDTO = new CustomerDTO();
		customerDTO.setCustomerId((String) mapCustomerDTO.get("customerId"));
		customerDTO.setFirstName((String) mapCustomerDTO.get("firstName"));
		customerDTO.setLastName((String) mapCustomerDTO.get("lastName"));
		customerDTO.setBirthDate((Date) mapCustomerDTO.get("birthDate"));
		customerDTO.setNationality((String) mapCustomerDTO.get("nationality"));
		customerDTO.setDocumentType(qwiaR002.executeDocumentGetDescription((String) mapCustomerDTO.get("documentCode")));
		customerDTO.setDocumentNumber((String) mapCustomerDTO.get("documentNumber"));
		customerDTO.setPhoneNumber((String) mapCustomerDTO.get("phoneNumber"));
		customerDTO.setEmail((String) mapCustomerDTO.get("email"));
		return customerDTO;
	}

	private CustomerDTO getCustomerDTOFromBackEnd(String documentTye, String documentNumber){
		CustomerDTO customerDTO = null;
		Map<String, Object> customerDTOBackEnd = this.interBackendConnectionUtils.invoke("UUAAT001010101", getMapParamsApi(documentTye, documentNumber));

		if (customerDTOBackEnd != null && customerDTOBackEnd.isEmpty()){
			customerDTO = new CustomerDTO();
			customerDTO.setCustomerId((String) customerDTOBackEnd.get("customerId"));
			customerDTO.setFirstName((String) customerDTOBackEnd.get("firstName"));
			customerDTO.setLastName((String) customerDTOBackEnd.get("lastName"));
			customerDTO.setNationality((String) customerDTOBackEnd.get("nationality"));
			customerDTO.setDocumentType((String) customerDTOBackEnd.get("documentType"));
			customerDTO.setDocumentNumber((String) customerDTOBackEnd.get("documentNumber"));
			customerDTO.setBirthDate((Date) customerDTOBackEnd.get("BirthDate"));
			customerDTO.setPhoneNumber((String) customerDTOBackEnd.get("phoneNumber"));
			customerDTO.setEmail((String) customerDTOBackEnd.get("email"));
		}
		return customerDTO;
	}

	private CustomerDTO getCustomerDTOHardCode(String documentType, String documentNumber) {
		List<CustomerDTO> listCustomerDTO = listCustomerDTO();
		Optional<CustomerDTO> optionalCustomerDTO = listCustomerDTO.stream()
				.filter(d -> d.getDocumentType().equals(documentType) &&
						d.getDocumentNumber().equals(documentNumber)
				)
				.findFirst();

		return optionalCustomerDTO.orElse(null);
	}

	private List<CustomerDTO> listCustomerDTO() {
		List<CustomerDTO> listDTO = new ArrayList<>();
		CustomerDTO cust1 = new CustomerDTO();
		CustomerDTO cust2 = new CustomerDTO();
		CustomerDTO cust3 = new CustomerDTO();
		Date date = new Date();
		// First cust1
		cust1.setCustomerId("1");
		cust1.setFirstName("Jhon");
		cust1.setLastName("Freeman");
		cust1.setBirthDate(date);
		cust1.setNationality("ES");
		cust1.setDocumentType("NIE");
		cust1.setDocumentNumber("12345678N");
		cust1.setPhoneNumber("+34612345678");
		cust1.setEmail("john.freeman@mail.com");
		// Second cust2
		cust2.setCustomerId("2");
		cust2.setFirstName("Juan");
		cust2.setLastName("Perez");
		cust2.setBirthDate(date);
		cust2.setNationality("ES");
		cust2.setDocumentType("NIE");
		cust2.setDocumentNumber("98765432N");
		cust1.setPhoneNumber("+34612345679");
		cust1.setEmail("juan.perez@mail.com");
		// Second cust3
		cust3.setCustomerId("3");
		cust3.setFirstName("Carlos");
		cust3.setLastName("Martín");
		cust3.setBirthDate(date);
		cust3.setNationality("ES");
		cust3.setDocumentType("NIE");
		cust3.setDocumentNumber("12341234N");
		cust3.setPhoneNumber("+34612345679");
		cust3.setEmail("carlos.martin@mail.com");
		listDTO.add(cust1);
		listDTO.add(cust2);
		listDTO.add(cust3);
		return listDTO;
	}

}
