package com.TelantXp.model;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TodoResponse {
	private Long id;
	private String name;
	private String descrption;
	private LocalDate startDate;
	private LocalDate endDate;
}
