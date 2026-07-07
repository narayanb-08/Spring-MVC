package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.model.Book;
import com.nt.service.IBookService;

@Controller
public class BookController {

	@Autowired 
	IBookService iBookService;
	@GetMapping("/")
	public String display() {
		return "home";
	}
	@GetMapping("/add")
	public String insertBook(@ModelAttribute Book book) {
		iBookService.addBook(book);
		return "result";
	}
}
