package com.bbva.qwia.lib.r002.impl;

import com.bbva.qwia.lib.r002.impl.bean.IdentificationDocument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QWIAR002Impl extends QWIAR002Abstract {

	private static final Logger LOGGER = LoggerFactory.getLogger(QWIAR002Impl.class);
	List<IdentificationDocument> listIdentificationDocument;
	{
		listIdentificationDocument = new ArrayList<>();
		listIdentificationDocument.add(new IdentificationDocument("1", "NIE"));
		listIdentificationDocument.add(new IdentificationDocument("2", "NIE"));
	}

	@Override
	public String executeDocumentGetCode(String description) {
		Optional<IdentificationDocument> documentType = listIdentificationDocument.stream()
				.filter(d -> d.getDescription().equals(description))
				.findFirst();
		LOGGER.info("executeDocumentGetCode - Dato obtenido: {}", documentType);

		return documentType.map(IdentificationDocument::getCode).orElse(null);
	}

	@Override
	public String executeDocumentGetDescription(String code) {
		Optional<IdentificationDocument> documentType = listIdentificationDocument.stream()
				.filter(d -> d.getCode().equals(code))
				.findFirst();
		LOGGER.info("executeDocumentGetDescription - Dato obtenido: {}", documentType);

		return documentType.map(IdentificationDocument::getDescription).orElse(null);
	}
}
