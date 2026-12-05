package in.coderarmy.soundsystem;

import org.springframework.stereotype.Component;

@Component
public class WhiteAlbum implements CompactDisc {

	private String title = "Abc Band";
	private String artist = "The Tigers";

	@Override
	public void play() {
		System.out.println("Playing: " + title + " by " + artist);
	}
}