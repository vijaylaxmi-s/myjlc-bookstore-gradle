package com.study.gradle.service;


import com.study.gradle.entity.Book;

import java.util.List;

public interface BookService {
	public List<Book> getAllBooks();
	public void addBook(Book book);
}
