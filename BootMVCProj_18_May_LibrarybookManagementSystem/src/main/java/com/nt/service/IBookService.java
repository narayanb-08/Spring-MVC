package com.nt.service;

import java.util.List;

import com.nt.model.Book;

public interface IBookService {

	public Book addBook(Book book);
	public List<Book>  getBook();
	public String updatebook(Book book);
	public String deleteBook(Long id);
}
