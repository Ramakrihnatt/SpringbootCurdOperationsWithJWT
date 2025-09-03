package com.TelantXp.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoDto {
    private Long id;
	private String name;
	private String descrption;
	private LocalDate startDate;
	private LocalDate endDate;

	
}
