package org.test.bookpub;

import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.boot.web.server.servlet.ConfigurableServletWebServerFactory;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class SessionTimeoutCustomizer implements WebServerFactoryCustomizer<ConfigurableServletWebServerFactory> {

	@Override
	public void customize(ConfigurableServletWebServerFactory factory) {
		factory.getSettings().getSession().setTimeout(Duration.ofMinutes(1));
	}
}
