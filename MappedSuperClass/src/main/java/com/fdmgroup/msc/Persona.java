
package com.fdmgroup.msc;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class Persona {
	
	private String firstName;
	private String lastname;
	
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public Persona(String firstName, String lastname) {
		super();
		this.firstName = firstName;
		this.lastname = lastname;
	}
	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Persona [firstName=" + firstName + ", lastname=" + lastname + "]";
	}
	
	

}
