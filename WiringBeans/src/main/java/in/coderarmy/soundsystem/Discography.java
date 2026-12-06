package in.coderarmy.soundsystem;

import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class Discography implements MediaPlayer{

	private String artist;
	private List<CompactDisc> compactDiscs;

	public Discography(String artist, List<CompactDisc> cds) {
		this.artist  = artist;
		this.compactDiscs = cds;
	}


	@Override
	public void play() {
		System.out.println("Music by : " + artist);
		for (CompactDisc compactDisc : compactDiscs) {
			compactDisc.play();
		}
	}
}
