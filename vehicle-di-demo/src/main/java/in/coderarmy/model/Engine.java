package in.coderarmy.model;

public class Engine {
	private final String type;
	private final int horsePower;

	public Engine(String type, int horsePower) {
		this.type = type;
		this.horsePower = horsePower;
	}

	public String spec() {
		return type + " (" + horsePower + "HP)";
	}
}
