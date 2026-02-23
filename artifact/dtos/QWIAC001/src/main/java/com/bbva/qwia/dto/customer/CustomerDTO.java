package com.bbva.qwia.dto.customer;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class CustomerDTO implements Serializable  {
	private static final long serialVersionUID = 2931699728946643245L;

	private String customerId;
	private String firstName;
	private String lastName;
	private Date birthDate;
	private String documentType;
	private String documentNumber;
	private String nationality;
	private String phoneNumber;
	private String email;

}
