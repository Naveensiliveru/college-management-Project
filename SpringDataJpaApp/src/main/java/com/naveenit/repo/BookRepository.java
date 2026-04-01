package com.naveenit.repo;

import org.springframework.data.repository.CrudRepository;

import com.naveenit.entity.Book;

public interface BookRepository  extends CrudRepository <Book, Integer>{

}
