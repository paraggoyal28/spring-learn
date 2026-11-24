package org.test.bookpub.entity;

import jakarta.persistence.Column;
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
	@Column(nullable = false, unique = true)
	private String isbn;
	private String title;
	private String description;

	protected Book() {}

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

	public Long getId() {
		return id;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public Author getAuthor() {
		return author;
	}

	public Publisher getPublisher() {
		return publisher;
	}

	public List<Reviewer> getReviewers() {
		return reviewers;
	}
}
