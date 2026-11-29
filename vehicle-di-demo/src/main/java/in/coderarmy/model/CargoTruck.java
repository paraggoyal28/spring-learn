package in.coderarmy.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("CargoTruck")
public class CargoTruck extends Vehicle {

	@Autowired
	public CargoTruck(@Qualifier("electricEngine") Engine engine) {
		super("Metro Cargo Truck", engine);
	}
}
