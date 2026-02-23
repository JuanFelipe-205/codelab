package com.bbva.qwia.lib.r001;

import com.bbva.qwia.dto.customer.CustomerDTO;

import java.util.List;

public interface QWIAR001 {

	CustomerDTO executeInsert(CustomerDTO customerDTO, String userCode, String branch);

	CustomerDTO executeUpdate(CustomerDTO customerDTO, String userCode, String branch);

	void executeDelete(String customerId);

	List<CustomerDTO> executeFinById(String customerId);

	List<CustomerDTO> executeFinByDocument(String documentType, String documentNumber);

	List<CustomerDTO> executeFinByAll();

}
