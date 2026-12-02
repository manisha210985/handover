package com.fdmgroup;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BOOK")
public class Book extends Media {
	
	private String author;

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	@Override
	public String toString() {
		return "Book [author=" + author + "]";
	}

	public Book(String author) {
		super();
		this.author = author;
	}

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	

}
