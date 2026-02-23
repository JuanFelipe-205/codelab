package com.bbva.qwia.lib.r001.impl;

import com.bbva.qwia.dto.customer.CustomerDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class QWIAR001Impl extends QWIAR001Abstract {

	private static final Logger LOGGER = LoggerFactory.getLogger(QWIAR001Impl.class);


	@Override
	public CustomerDTO executeInsert(CustomerDTO customerDTO, String userCode, String branch) {
		return null;
	}

	@Override
	public CustomerDTO executeUpdate(CustomerDTO customerDTO, String userCode, String branch) {
		return null;
	}

	@Override
	public void executeDelete(String customerId) {

	}

	@Override
	public List<CustomerDTO> executeFinById(String customerId) {
		return List.of();
	}

	@Override
	public List<CustomerDTO> executeFinByDocument(String documentType, String documentNumber) {
		return List.of();
	}

	@Override
	public List<CustomerDTO> executeFinByAll() {
		return List.of();
	}
}
