package in.coderarmy.config;

import in.coderarmy.model.Engine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FleetConfig {

	@Bean
	public Engine dieselEngine() {
		return new Engine("2.2L Turbo Diesel", 170);
	}

	@Bean
	public Engine electricEngine() {
		return new Engine("Dual-Motor EV", 320);
	}

}
