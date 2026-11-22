package org.test.bookpub.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Publisher {
	@Id
	@GeneratedValue
	private Long id;
	private String name;
	@OneToMany(mappedBy="publisher")
	private List<Book> books;

	protected Publisher() {}

	public Publisher(String name) {
		this.name = name;
	}
}
