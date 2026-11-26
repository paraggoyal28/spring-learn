package org.test.bookpubstarter.dbcount;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Collection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DbCountAutoConfiguration {
	@Bean
	@ConditionalOnMissingBean
	public DbCountRunner dbCountRunner(Collection<JpaRepository> repositories) {
		return new DbCountRunner(repositories);
	}
}
