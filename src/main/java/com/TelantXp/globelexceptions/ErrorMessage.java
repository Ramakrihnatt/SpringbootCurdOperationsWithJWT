package com.TelantXp.globelexceptions;

import java.util.Date;

public class ErrorMessage {

	private Date arrived;
	private String message;
	public ErrorMessage(Date date, String message) {
		super();
		this.arrived = date;
		this.message = message;
	}
	
	
}
