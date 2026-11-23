package org.test.bookpub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.bookpub.entity.Reviewer;

@Repository
public interface ReviewerRepository extends JpaRepository<Reviewer, Long> {

}
