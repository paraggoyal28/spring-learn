package concert;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan("concert")
public class ConcertApp {


	public static void main(String[] args) {
    	try (AnnotationConfigApplicationContext context =
					new AnnotationConfigApplicationContext(ConcertApp.class)) {
			Performance performance = context.getBean(Performance.class);
			performance.perform();

			Encoreable encoreable = (Encoreable) performance;
			encoreable.performEncore();
		} catch (Exception e) {

		}
	}
}
