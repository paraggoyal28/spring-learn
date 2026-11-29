package in.coderarmy.service;

import in.coderarmy.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class FleetService {
	private final Vehicle primaryVehicle;
	private Vehicle backupVehicle;

	// 3. Constructor @Autowired: required dependency injected up first
	@Autowired
	public FleetService(@Qualifier("CommuteVan") Vehicle primaryVehicle) {
		this.primaryVehicle = primaryVehicle;
	}

	// 4. Setter @Autowired: optional or post-constructor dependency
	@Autowired(required = false)
	public void setBackupVehicle(@Qualifier("CargoTruck") Vehicle backupVehicle) {
		this.backupVehicle = backupVehicle;
		if (this.backupVehicle != null) {
			this.backupVehicle.setAssignedDriver("Rohan");
		}
	}

	public void printFleetStatus() {
		primaryVehicle.setAssignedDriver("Anita");
		System.out.println("Primary: " + primaryVehicle.describe());
		if (backupVehicle != null) {
			System.out.println("Backup: " + backupVehicle.describe());
		}
	}
}
