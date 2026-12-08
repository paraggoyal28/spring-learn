package in.coderarmy.soundsystem;

import in.coderarmy.annotations.Fruity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CDPlayer implements MediaPlayer {
	private CompactDisc cd;

	@Autowired
	@Fruity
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
