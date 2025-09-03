package com.TelantXp.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateTodoRequsetModel {
	
	@NotNull(message = "Todo Name Must be Not Null")
	private String name;
	@Size(min=5, message="Descrption must be 5 Charactor ")
	private String descrption;
	@NotNull(message = "startDate Must be Not Null")
	private LocalDate startDate;
	@NotNull(message = "endDate Must be Not Null")
	private LocalDate endDate;

}
