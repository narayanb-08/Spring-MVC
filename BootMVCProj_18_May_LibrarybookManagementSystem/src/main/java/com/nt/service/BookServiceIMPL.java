package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.model.Book;
import com.nt.repository.BookRepository;

@Service
public class BookServiceIMPL implements IBookService{
	@Autowired
	BookRepository bookRepository;

	@Override
	public Book addBook(Book book) {
		return bookRepository.save(book);
	}

	@Override
	public List<Book> getBook() {
		List<Book> all = bookRepository.findAll();
		if(all.isEmpty()){
			return null;
		}
		return all;
	}

	@Override
	public String updatebook(Book book) {
		Optional<Book> byId = bookRepository.findById(book.getId());
		if(byId.isPresent()) {
			Book dbBook = byId.get();
			dbBook.setTitle(book.getTitle());
			dbBook.setAuthor(book.getAuthor());
			dbBook.setGeneration(book.getGeneration());
			dbBook.setPrice(book.getPrice());
			dbBook.setStatus(book.getStatus());
			
			bookRepository.save(dbBook);
			return "book Updated Succesfully ........";
			//book.setPrice();
		}
		return "Book Not Found!!!!!!!!";
	}

	@Override
	public String deleteBook(Long id) {
		// TODO Auto-generated method stub
		bookRepository.deleteById(id);
		return "Deleted Succesfully ";
	}
	

}
