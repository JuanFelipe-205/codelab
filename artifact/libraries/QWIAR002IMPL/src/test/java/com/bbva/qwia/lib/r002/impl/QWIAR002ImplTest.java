package com.bbva.qwia.lib.r002.impl;

import com.bbva.elara.domain.transaction.Context;
import com.bbva.elara.domain.transaction.ThreadContext;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;


public class QWIAR002ImplTest {

	@InjectMocks
	private QWIAR002Impl qwiaR002;

	@Before
	public void setUp(){
		MockitoAnnotations.initMocks(this);
		ThreadContext.set(new Context());
	}

	@Test
	public void executeDocumentGetCode(){
		Assert.assertEquals("1", qwiaR002.executeDocumentGetCode("NIE"));
	}

	@Test
	public void executeDocumentGetDescription(){
		Assert.assertEquals("NIE", qwiaR002.executeDocumentGetDescription("1"));
	}

}
