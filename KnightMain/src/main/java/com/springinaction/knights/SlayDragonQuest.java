package com.springinaction.knights;

import java.io.PrintStream;

public class SlayDragonQuest implements Quest {
	private PrintStream printStream;

	public SlayDragonQuest(PrintStream stream) {
		this.printStream = stream;
	}

	public void embark() {
		printStream.println("Embarking on quest to slay the dragon!");
	}
}
