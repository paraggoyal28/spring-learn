package concert;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BlankDisc implements CompactDisc {
	private String title;
	private String artist;
	private List<String> tracks;

	BlankDisc() {}

	BlankDisc(String title, String artist, List<String> tracks) {
		this.title = title;
		this.artist = artist;
		this.tracks = tracks;
	}


	public void setTitle(String title) {
	    this.title = title;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}

	public void setTracks(List<String> tracks) {
		this.tracks = tracks;
	}

	@Override
	public void playTrack(int trackNumber) {
		if (trackNumber >= tracks.size()) return;
		System.out.println(tracks.get(trackNumber));
	}
}
