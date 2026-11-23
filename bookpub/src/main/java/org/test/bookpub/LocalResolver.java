package org.test.bookpub;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.LocaleResolver;

@Component
public class LocalResolver {
	@Autowired
	private LocaleResolver localeResolver;

	@PostConstruct
	public void printLocaleResolver() {
		System.out.println(localeResolver.getClass().getName());
	}
}
