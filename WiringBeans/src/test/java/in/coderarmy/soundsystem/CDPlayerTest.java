package in.coderarmy.soundsystem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.assertj.core.api.Assertions.assertThat;

@SpringJUnitConfig(SoundSystemConfig.class)
@ExtendWith(OutputCaptureExtension.class)
@ActiveProfiles("prod")
public class CDPlayerTest {

	@Autowired
	private CompactDisc cd;

	@Autowired
	private MediaPlayer player;

	@Test
	public void play(CapturedOutput output) {
		player.play();
		assertThat(output).contains(
				"Playing: Sgt. Peppers Lonely Hearts Club Band by The Beattles");
	}

	@Test
	public void cdShouldNotResult() {
		assertNotNull(cd);
	}
}
