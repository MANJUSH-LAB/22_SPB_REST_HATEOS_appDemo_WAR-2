package com.mkorg.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.mkorg.bindings.Book;

@RestController
public class BookRestController {
	// http://localhost:8081/book/isbn
	@GetMapping(value = "/book/{isbn}", produces = "application/json")
	public Book getBookInfoBook(@PathVariable("isbn") String isbn) {

		// logic
		Book b = new Book(isbn, "Spring", 300.00, "Rod Johnson");
//creating the link to re direct all additional list of books
		Link link = WebMvcLinkBuilder.linkTo
				(WebMvcLinkBuilder.methodOn(BookRestController.class)
				.getAllBooks())
				.withSelfRel();
		
		b.add(link);

		System.out.println(b);
		return b;

	}

	// http://localhost:8081/books
	@GetMapping(value = "/books", produces = "application/json")
	public List<Book> getAllBooks() {
		Book b1 = new Book("ISBN001", "Spring", 300.00, "Rod Johnson");
		Book b2 = new Book("ISBN002", "Spring Boot", 900.00, "Rod Johnson");
		Book b3 = new Book("ISBN003", "Spring", 300.00, "Rod Manson");
		Book b4 = new Book("ISBN004", "Spring Cloud", 500.00, "Smith Wilson");
		Book b5 = new Book("ISBN005", "Spring", 800.00, "Rod Johnson");
		Book b6 = new Book("ISBN006", "Spring REST", 300.00, "Rod Johnson");
		Book b7 = new Book("ISBN007", "Spring", 300.00, "Rod Johnson");

		List<Book> books = new ArrayList<Book>();
		books.add(b1);
		books.add(b2);
		books.add(b3);
		books.add(b4);
		books.add(b5);
		books.add(b6);
		books.add(b7);
		System.out.println(books);
		return books;
	}

}
