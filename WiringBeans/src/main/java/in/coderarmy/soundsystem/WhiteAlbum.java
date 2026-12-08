package in.coderarmy.soundsystem;

import in.coderarmy.annotations.Cold;
import in.coderarmy.annotations.Fruity;
import org.springframework.stereotype.Component;

@Component
@Cold
@Fruity
public class WhiteAlbum implements CompactDisc {

	private String title = "Abc Band";
	private String artist = "The Tigers";

	@Override
	public void play() {
		System.out.println("Playing: " + title + " by " + artist);
	}
}