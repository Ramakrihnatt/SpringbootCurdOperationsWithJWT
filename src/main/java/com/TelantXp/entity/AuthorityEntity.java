package com.TelantXp.entity;

import java.io.Serializable;
import java.util.Collection;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="authorities")
public class AuthorityEntity implements Serializable {

	
	public AuthorityEntity(String name) {
		// TODO Auto-generated constructor stub
		this.name = name;
	}

	private static final long serialVersionUID = 8745612374656964800L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(nullable = false, length = 100)
	private String name;
	
	@ManyToMany(mappedBy = "authorities")
	private Collection<RolesEntity> roles;

}
