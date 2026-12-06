package in.coderarmy.soundsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
public class CDPlayer implements MediaPlayer {
	private CompactDisc cd;

	//@Autowired
	public void setCompactDisc(CompactDisc cd) {
		this.cd = cd;
	}

	public CDPlayer(CompactDisc cd) {
		this.cd = cd;
	}

	public void play() {
		cd.play();
	}
}
