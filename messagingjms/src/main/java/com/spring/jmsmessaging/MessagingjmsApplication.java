package com.spring.jmsmessaging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jms.autoconfigure.DefaultJmsListenerContainerFactoryConfigurer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.config.JmsListenerContainerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.support.converter.JacksonJsonMessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;

import jakarta.jms.ConnectionFactory;

@SpringBootApplication
@EnableJms
public class MessagingjmsApplication {

	@Bean
	public JmsListenerContainerFactory<?> myFactory(ConnectionFactory connectionFactory,
			DefaultJmsListenerContainerFactoryConfigurer configurer) {
		DefaultJmsListenerContainerFactory factory = 
				new DefaultJmsListenerContainerFactory();
		//. This provides all auto configured defaults to this factory, including
		// the message converter
		configurer.configure(factory, connectionFactory);
		// We could still override some settings 
		return factory;
	}
	
	@Bean // Serialize messages content to json using TextMessage
	public MessageConverter jacksonJmsMessageConverter() {
		JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();		
		converter.setTargetType(MessageType.TEXT);
		converter.setTypeIdPropertyName("_type");
		return converter;
	}
	
	
	public static void main(String[] args) {
		// Launch the application
		ConfigurableApplicationContext context = 
				SpringApplication.run(MessagingjmsApplication.class, args);
		
		JmsTemplate template = context.getBean(JmsTemplate.class);
		
		// Send a message with a POJO - the template reuse the message converter
		System.out.println("Sending an email message");
		template.convertAndSend("mailbox", new Email("info@example.com", "Hello"));
	}

}
