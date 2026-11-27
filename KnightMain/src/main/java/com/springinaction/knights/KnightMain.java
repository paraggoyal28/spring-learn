package com.springinaction.knights;

//import com.springinaction.knights.configuration.KnightConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class KnightMain {
	public static void main(String[] args) throws Exception {
		try (ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("META-INF/spring/knight.xml")) {
			Knight knight = context.getBean(Knight.class);
			knight.embarkOnQuest();
		}
	}
}
