package com.naveenit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naveenit.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
