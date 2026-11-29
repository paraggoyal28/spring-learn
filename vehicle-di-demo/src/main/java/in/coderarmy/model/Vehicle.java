package in.coderarmy.model;

public abstract class Vehicle {
	final String model;
	final Engine engine;
	String assignedDriver;

	public Vehicle(String model, Engine engine) {
		this.model = model;
		this.engine = engine;
	}

	public void setAssignedDriver(String assignedDriver) {
		this.assignedDriver = assignedDriver;
	}

	public String describe() {
		String driver = (assignedDriver != null) ? assignedDriver : "Unassigned";
		return model + " with " + engine.spec() + " | Driver: " + driver;
	}
}
