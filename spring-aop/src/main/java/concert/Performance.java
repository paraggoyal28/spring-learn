package concert;

import org.springframework.stereotype.Component;

@Component
public class Performance {
	public void perform() throws Exception {
		System.out.println("Dance Performance!");
	}
}
