package in.coderarmy.soundsystem;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SgtPeppers implements CompactDisc {
	private String title = "Sgt. Peppers Lonely Hearts Club Band";
	private String artist = "The Beattles";

	public void play() {
		System.out.println("Playing: " + title + " by " + artist);
	}
}
