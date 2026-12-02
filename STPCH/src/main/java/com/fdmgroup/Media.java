package com.fdmgroup;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="ENTITY_TYPE", discriminatorType = DiscriminatorType.STRING)
public abstract class Media {
	
	@jakarta.persistence.Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int Id;
	
	private String name;

	public String getName() {
		return name;
	}

	
	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	@Override
	public String toString() {
		return "Media [Id=" + Id + ", name=" + name + "]";
	}

	public Media(int id, String name) {
		super();
		Id = id;
		this.name = name;
	}

	public Media() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	

}
