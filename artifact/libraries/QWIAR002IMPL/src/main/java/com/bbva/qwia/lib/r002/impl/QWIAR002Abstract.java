package com.bbva.qwia.lib.r002.impl;

import com.bbva.elara.configuration.manager.application.ApplicationConfigurationService;
import com.bbva.elara.library.AbstractLibrary;
import com.bbva.qwia.lib.r002.QWIAR002;

/**
 * This class automatically defines the libraries and utilities that it will use.
 */
public abstract class QWIAR002Abstract extends AbstractLibrary implements QWIAR002 {

	protected ApplicationConfigurationService applicationConfigurationService;


	/**
	* @param applicationConfigurationService the this.applicationConfigurationService to set
	*/
	public void setApplicationConfigurationService(ApplicationConfigurationService applicationConfigurationService) {
		this.applicationConfigurationService = applicationConfigurationService;
	}

}