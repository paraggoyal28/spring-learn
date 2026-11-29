package in.coderarmy;

import in.coderarmy.service.FleetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DispatchController {

	// 5. Field @Autowired: quick wiring without a constructor
	@Autowired
	private FleetService fleetService;

	public void dispatchAll() {
		fleetService.printFleetStatus();
	}
}
