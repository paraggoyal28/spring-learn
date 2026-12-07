package in.coderarmy.soundsystem;

import org.springframework.stereotype.Component;

@Component
public class GrayTunes implements CompactDisc {

	private String title = "Gray Tunes";
	private String artist = "De vill";

	@Override
	public void play() {
		System.out.println("Playing: " + title + " by " + artist);
	}
}