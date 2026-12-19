package concert;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan("concert")
public class ConcertApp {


	public static void main(String[] args) {
    	try (ClassPathXmlApplicationContext context =
					new ClassPathXmlApplicationContext("classpath:spring.xml")) {
			Performance performance = context.getBean(Performance.class);
			performance.perform();
 		} catch (Exception e) {
		//	e.printStackTrace();
		}
	}
}
