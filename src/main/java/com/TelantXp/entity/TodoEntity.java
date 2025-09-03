package com.TelantXp.entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "Todos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TodoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long ID;
	@Column
	private String name;
	@Column
	private String descrption;
	@Column
	private LocalDate startDate;
	@Column
	private LocalDate endDate;
	
	@ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	@JoinColumn(name="user_id")
	private UserEntity user;
}
