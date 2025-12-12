package com.example.bookstore.repository;

import com.example.bookstore.dto.request.BookRequest;
import com.example.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByName(String name);
//    @Query("select  b from  Book  where  b.name like :name")
//    List<Book> findByNameSearch(String name);

    List<Book> findByNameContains(String name);

}
