package com.bbva.qwia.lib.r001;

import com.bbva.qwia.dto.customer.CustomerDTO;

import java.util.List;

public interface QWIAR001 {

	CustomerDTO executeInsert(CustomerDTO customerDTO, String userCode, String entity);

	CustomerDTO executeUpdate(CustomerDTO customerDTO, String userCode, String entity);

	void executeDelete(String customerId);

	List<CustomerDTO> executeFindById(String customerId);

	List<CustomerDTO> executeFindByDocument(String documentType, String documentNumber);

	List<CustomerDTO> executeFindAll();

}
