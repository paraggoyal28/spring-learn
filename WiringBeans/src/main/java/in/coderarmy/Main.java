package in.coderarmy;


import in.coderarmy.soundsystem.BlankDisc;
import in.coderarmy.soundsystem.CDPlayer;
import in.coderarmy.soundsystem.CompactDisc;
import in.coderarmy.soundsystem.Discography;
import in.coderarmy.soundsystem.MagicBean;
import in.coderarmy.soundsystem.MediaPlayer;
import in.coderarmy.soundsystem.SoundSystemConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.env.MapPropertySource;

import java.util.Map;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//@SpringBootApplication
//@SpringBootApplication
@SpringBootApplication
public class Main {

	@Autowired
	BlankDisc blankDisc;

	public static void main(String[] args) {
//		ClassPathXmlApplicationContext context =
//				new ClassPathXmlApplicationContext("classpath:spring.xml");
//
//		MediaPlayer player1 = (MediaPlayer) configApplicationContext.getBean("mediaPlayer");
//		MediaPlayer player2 = (MediaPlayer) configApplicationContext.getBean("mediaPlayer2");
//
//		CompactDisc disc1 = (CompactDisc) configApplicationContext.getBean("sgtPeppers");
//		CompactDisc disc2 = (CompactDisc) configApplicationContext.getBean("sgtPeppers");
//
//		System.out.println(player1 == player2);
//		System.out.println(disc1 == disc2);


//		context.getEnvironment().getPropertySources()
//				.addFirst(
//						new MapPropertySource("custom", Map.of(
//								"magic", "abc",
//								"spring.profiles.active", "dev"
//						))
//				);
	//	context.register(SoundSystemConfig.class);
	//	context.refresh();



//		CompactDisc compactDisc = context.getBean(CompactDisc.class);
//		compactDisc.play();
		System.setProperty("disc.title", "Dooriyan");
		System.setProperty("disc.artist", "Atif");
		System.setProperty("disc.electronics", "Pen,Pencil,Printer,Cable,Drawer,Phone");

		try (var context = new ClassPathXmlApplicationContext("classpath:spring.xml")) {

			CompactDisc blankDisc = context.getBean("blankDisc", CompactDisc.class);
			blankDisc.play();
		}

	}
}