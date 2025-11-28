package com.infnet.TP3_MDSS.repository;

import com.infnet.TP3_MDSS.domain.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {
}