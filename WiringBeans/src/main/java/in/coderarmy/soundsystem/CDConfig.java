package in.coderarmy.soundsystem;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class CDConfig {
	@Bean
	@Profile("dev")
	public CompactDisc sgtPepper() {
		return new SgtPeppers();
	}

	@Bean
	@Profile("qa")
	public CompactDisc whiteAlbum() {
		return new WhiteAlbum();
	}

	@Bean
	@Profile("prod")
	public CompactDisc grayTunes() {
		return new GrayTunes();
	}
}
