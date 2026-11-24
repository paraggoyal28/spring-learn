package org.test.bookpub.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.support.RequestContextUtils;
import org.test.bookpub.entity.Book;
import org.test.bookpub.entity.Reviewer;
import org.test.bookpub.model.ISBN;
import org.test.bookpub.repository.BookRepository;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
	@Autowired
	private BookRepository bookRepository;

	@RequestMapping(value = "", method= RequestMethod.GET)
	public Iterable<Book> getAllBooks() {
		return bookRepository.findAll();
	}


	@GetMapping("/test")
	public String test(HttpServletRequest request) {

		LocaleResolver resolver =
				RequestContextUtils.getLocaleResolver(request);

		System.out.println(resolver.getClass().getName());

		return "test";
	}

	@GetMapping("/{isbn}")
	public Book getBook(@PathVariable ISBN isbn) {
		// System.out.println("Get Book by isbn " + isbn.getIsbn());
		return bookRepository.findBookByIsbn(isbn.getIsbn());
	}

	@GetMapping("/{isbn}/reviewers")
	public List<Reviewer> getReviewers(@PathVariable("isbn") Book book) {
		return book.getReviewers();
	}

	@GetMapping("/session")
	public String getSessionId(HttpServletRequest request) {
		HttpSession session = request.getSession();
		return "Active Session ID: " + session.getId()
				+ " | Max Inactive (s): " + session.getMaxInactiveInterval()
				+ " | Is New: " + session.isNew();
	}
}
