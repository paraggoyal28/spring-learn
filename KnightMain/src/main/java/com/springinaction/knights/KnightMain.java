package com.springinaction.knights;

import com.springinaction.knights.configuration.KnightConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class KnightMain {
	public static void main(String[] args) throws Exception {
		try (AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(KnightConfig.class)) {
			Knight knight = context.getBean(Knight.class);
			knight.embarkOnQuest();
		}
	}
}
