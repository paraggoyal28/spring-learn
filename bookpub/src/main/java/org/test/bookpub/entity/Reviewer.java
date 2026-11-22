package org.test.bookpub.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Reviewer {
	@Id
	@GeneratedValue
	private Long id;
	private String firstName;
	private String lastName;

	protected Reviewer() {}

	public Reviewer(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
}
