package com.example.library.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.management.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

}