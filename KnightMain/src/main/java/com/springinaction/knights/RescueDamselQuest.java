package com.springinaction.knights;

import java.io.PrintStream;

public class RescueDamselQuest implements Quest{

	PrintStream printStream;

	RescueDamselQuest(PrintStream printStream) {
		this.printStream = printStream;
	}

	@Override
	public void embark() {
		printStream.println("Embarking on quest to rescue the damsel in distress");
	}
}
