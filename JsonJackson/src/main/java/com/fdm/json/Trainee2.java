package com.fdm.json;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Trainee2 {
	
	@JsonIgnore
	private int id;

	@JsonProperty("name")
	private String lastName;
	
	

	public Trainee2() {
		
	}



	public Trainee2(int id, String lastName) {
		
		this.id = id;
		this.lastName = lastName;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getLastName() {
		return lastName;
	}



	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	

}
