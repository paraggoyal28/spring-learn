package in.coderarmy.soundsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import java.util.Arrays;

@Configuration
@PropertySource("classpath:application.properties")
public class CDConfig {

	@Autowired
	Environment environment;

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

//	@Bean
//	public CompactDisc blankDisc() {
//		System.out.println(Arrays.toString(environment.getActiveProfiles()));
//		System.out.println(environment.acceptsProfiles(new String[]{"prod"}));
//		return new BlankDisc(environment.getProperty("disc.title", "Baatein"),
//				environment.getProperty("disc.artist", "Atif"));
//	}
}
