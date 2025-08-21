package com.study.gradle.dao;

import com.study.gradle.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;



public interface BookDAO extends JpaRepository<Book, Integer>{

}
