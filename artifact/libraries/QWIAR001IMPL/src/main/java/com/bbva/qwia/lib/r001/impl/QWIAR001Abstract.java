package com.bbva.qwia.lib.r001.impl;

import com.bbva.elara.configuration.manager.application.ApplicationConfigurationService;
import com.bbva.elara.library.AbstractLibrary;
import com.bbva.elara.utility.api.connector.APIConnector;
import com.bbva.elara.utility.interbackend.InterBackendConnectionUtils;
import com.bbva.elara.utility.jdbc.JdbcUtils;
import com.bbva.qwia.lib.r001.QWIAR001;
import com.bbva.qwia.lib.r002.QWIAR002;

/**
 * This class automatically defines the libraries and utilities that it will use.
 */
public abstract class QWIAR001Abstract extends AbstractLibrary implements QWIAR001 {

	protected ApplicationConfigurationService applicationConfigurationService;

	protected JdbcUtils jdbcUtils;

	protected APIConnector internalApiConnector;

	protected InterBackendConnectionUtils interBackendConnectionUtils;

	protected QWIAR002 qwiaR002;


	/**
	* @param applicationConfigurationService the this.applicationConfigurationService to set
	*/
	public void setApplicationConfigurationService(ApplicationConfigurationService applicationConfigurationService) {
		this.applicationConfigurationService = applicationConfigurationService;
	}

	/**
	* @param jdbcUtils the this.jdbcUtils to set
	*/
	public void setJdbcUtils(JdbcUtils jdbcUtils) {
		this.jdbcUtils = jdbcUtils;
	}

	/**
	* @param internalApiConnector the this.internalApiConnector to set
	*/
	public void setInternalApiConnector(APIConnector internalApiConnector) {
		this.internalApiConnector = internalApiConnector;
	}

	/**
	* @param interBackendConnectionUtils the this.interBackendConnectionUtils to set
	*/
	public void setInterBackendConnectionUtils(InterBackendConnectionUtils interBackendConnectionUtils) {
		this.interBackendConnectionUtils = interBackendConnectionUtils;
	}

	/**
	* @param qwiaR002 the this.qwiaR002 to set
	*/
	public void setQwiaR002(QWIAR002 qwiaR002) {
		this.qwiaR002 = qwiaR002;
	}

}