package org.test.bookpub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.bookpub.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
	public Book findBookByIsbn(String isbn);
}
