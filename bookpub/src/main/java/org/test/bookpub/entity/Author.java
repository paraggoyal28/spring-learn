package org.test.bookpub.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Author {
	@Id
	@GeneratedValue
	private Long id;
	private String firstName;
	private String lastName;
	@OneToMany(mappedBy="author")
	private List<Book> books;

	protected Author() {}

	public Author(String firstName, String lastName) {
		// skipping implementation to save space
		this.firstName = firstName;
		this.lastName = lastName;
	}
}
