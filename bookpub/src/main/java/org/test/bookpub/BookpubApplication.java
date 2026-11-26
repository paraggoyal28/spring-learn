package org.test.bookpub;

import org.apache.commons.logging.LogFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.test.bookpubstarter.dbcount.DbCountRunner;import org.test.bookpubstarter.dbcount.EnableDbCounting;

import java.util.Collection;
import java.util.logging.Logger;

@SpringBootApplication
@EnableScheduling
@EnableDbCounting
public class BookpubApplication {

	protected final Logger logger = Logger.getLogger(getClass().getName());

	public static void main(String[] args) {
		SpringApplication.run(BookpubApplication.class, args);
	}

	@Bean
	public StartupRunner scheduleRunner() {
		return new StartupRunner();
	}

//	@Bean
//	public DbCountRunner dbCountRunner(Collection<JpaRepository> repositoryCollection) {
//		return new DbCountRunner(repositoryCollection) {
//			@Override
//			public void run(String... args) throws Exception {
//				logger.info("Manuall declared DbCountRunner");
//			}
//		};
//	}
}
