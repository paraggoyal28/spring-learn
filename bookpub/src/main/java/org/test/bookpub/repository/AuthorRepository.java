package org.test.bookpub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.bookpub.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
}
