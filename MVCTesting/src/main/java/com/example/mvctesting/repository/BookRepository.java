package com.example.mvctesting.repository;

import com.example.mvctesting.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

	void deleteAll();
}