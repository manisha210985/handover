package com.fdmgroup;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Runner {

	public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("JoinedSubClass");
	EntityManager em = emf.createEntityManager();
	
	em.getTransaction().begin();
	{
		User user1 = new User();
		user1.setEmail("user1@email.com");
		user1.setFirstName("User1FirstName");
		user1.setLastName("User2LastName");
		user1.setRole("TRainee");
		em.persist(user1);
	}
	em.getTransaction().commit();
	}
	
	//Fetching, Updating and Deleting data

}
