package com.ss.mobile.billing.model;

import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

@Entity
@Table(name = "ROLE_M")
@Where(clause = "RECORD_STATUS=1")
public class RoleModel extends ObjectModel {

	private static final long serialVersionUID = 1L;
	

	private String role;
	private String description;
		
	
	public RoleModel() {
		super();
	}
	
	public RoleModel(String role, String description) {
		this.role = role;
		this.description = description;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Override
	public String toString() {
		return "RoleModel [role=" + role + ", description=" + description + "]";
	}

}
