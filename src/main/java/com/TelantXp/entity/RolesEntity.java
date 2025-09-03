package com.TelantXp.entity;

import java.io.Serializable;
import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class RolesEntity implements Serializable {

	private static final long serialVersionUID = -943308500713452748L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(nullable = false, length = 100)
	private String name;

	@ManyToMany(mappedBy = "roles")
	private Collection<UserEntity> users;

	@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
	@JoinTable(
		    name = "roles_authorities", // Correct table name
		    joinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"),
		    inverseJoinColumns = @JoinColumn(name = "authority_id", referencedColumnName = "id")
		)
	private Collection<AuthorityEntity> authorities;

	public RolesEntity(String name) {
		this.name = name;
	}

}
