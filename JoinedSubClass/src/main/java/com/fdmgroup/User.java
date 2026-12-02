package com.fdmgroup;

import jakarta.persistence.Entity;

@Entity
public class User extends Person{
	
	private String role;
	private String email;
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "User [role=" + role + ", email=" + email + "]";
	}
	public User(int id, String firstName, String lastName, String role, String email) {
		super(id, firstName, lastName);
		this.role = role;
		this.email = email;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(int id, String firstName, String lastName) {
		super(id, firstName, lastName);
		// TODO Auto-generated constructor stub
	}
	
	

}
