package com.fdmgroup.msc;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Runner {

		

		public static void main(String[] args) {
			
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("MappedSuperClass");
			EntityManager em=emf.createEntityManager();
			
			
			em.getTransaction().begin();
			{
				
				User user1= new User();
				user1.setFirstName("Manisha");
				user1.setLastname("Singh");
				em.persist(user1);
				
				}
			
			em.getTransaction().commit();
			
			//fetch some data
			User persistedUser = em.find(User.class, 1);
			System.out.println(persistedUser.getFirstName());
			System.out.println(persistedUser.getLastname());
			
			//Updating
			em.getTransaction().begin();
			persistedUser.setFirstName("Priyanka");
			persistedUser.setLastname("Chaudhary");
			em.getTransaction().commit();
			
			//Deleting record
			em.getTransaction().begin();
			em.remove(persistedUser);
			em.getTransaction().commit();
			

	}

}
