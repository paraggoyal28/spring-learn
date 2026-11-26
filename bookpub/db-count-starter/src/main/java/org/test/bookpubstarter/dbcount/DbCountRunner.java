package org.test.bookpubstarter.dbcount;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.logging.Logger;

public class DbCountRunner implements CommandLineRunner {
	protected  final Logger logger = Logger.getLogger(DbCountRunner.class.getName());
	private Collection<JpaRepository> repositories;

	public DbCountRunner(Collection<JpaRepository> repositories) {
		this.repositories = repositories;
	}

	@Override
	public void run(String... args) throws Exception {
		repositories.forEach(jpaRepository -> {
			logger.info(String.format("%s has %s entries",
					getRepositoryName(jpaRepository.getClass()),
					jpaRepository.count()));

		});
	}

	private  String getRepositoryName(Class crudRepositoryClass) {
		for (Class repositoryInterface: crudRepositoryClass.getInterfaces()) {
			System.out.println("Repository Interface: " + repositoryInterface.getName());
			if (repositoryInterface.getName().startsWith("org.test.bookpub.repository")) {
				return repositoryInterface.getSimpleName();
			}
		}
		return "UnknownRepository";
	}
}