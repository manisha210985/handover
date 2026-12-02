package com.fdmgroup;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Runner {

	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("STPCH");
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		{
			Book book1 = new Book();
			book1.setName("LOTR");
			book1.setAuthor("JRRT");
			em.persist(book1);
			
			TVShow tvs1 = new TVShow();
			tvs1.setName("Friends");
			tvs1.setSeasons(10);
			em.persist(tvs1);
			
		}
		em.getTransaction().commit();
		
		//Fetching data
		Book persistedBook = em.find(Book.class, 1);
		TVShow persistedTVs = em.find(TVShow.class, 2);
		
		System.out.println(persistedBook.getName());
		System.out.println(persistedTVs.getName());
		
		//Deleting data
		
		em.getTransaction().begin();
		{
			em.remove(persistedTVs);
			em.remove(persistedBook);
		}
		em.getTransaction().commit();

	}

}
