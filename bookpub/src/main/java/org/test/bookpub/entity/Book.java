package org.test.bookpub.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.List;

@Entity
public class Book {
	@Id
	@GeneratedValue
	private Long id;
	private String isbn;
	private String title;
	private String description;

	// one author can write many books
	@ManyToOne
	private Author author;

	// one publisher can publish many books
	@ManyToOne
	private Publisher publisher;

	// one book can be reviewed by many reviewers
	// one reviewer can review many books
	@ManyToMany
	private List<Reviewer> reviewers;

	public Book(String isbn, String title, Author author,
				Publisher publisher) {
		this.isbn = isbn;
		this.title = title;
		this.author = author;
		this.publisher = publisher;
	}
}
