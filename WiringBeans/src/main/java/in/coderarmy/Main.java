package in.coderarmy;


import in.coderarmy.config.CDPlayerConfig;
import in.coderarmy.soundsystem.BlankDisc;
import in.coderarmy.soundsystem.CompactDisc;
import in.coderarmy.soundsystem.Discography;
import in.coderarmy.soundsystem.MediaPlayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext configApplicationContext =
				new ClassPathXmlApplicationContext("spring.xml");
//
//		MediaPlayer player1 = (MediaPlayer) configApplicationContext.getBean("mediaPlayer");
//		MediaPlayer player2 = (MediaPlayer) configApplicationContext.getBean("mediaPlayer2");
//
//		CompactDisc disc1 = (CompactDisc) configApplicationContext.getBean("sgtPeppers");
//		CompactDisc disc2 = (CompactDisc) configApplicationContext.getBean("sgtPeppers");
//
//		System.out.println(player1 == player2);
//		System.out.println(disc1 == disc2);

		CompactDisc compactDisc = configApplicationContext.getBean(BlankDisc.class);

		compactDisc.play();



	}
}