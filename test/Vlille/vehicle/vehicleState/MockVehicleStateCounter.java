package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;

public class MockVehicleStateCounter extends VehicleState {
	
	public int count_updateDurability;
	public int count_updateBattery;
	
	public MockVehicleStateCounter(Vehicle vehicle) {
		super(vehicle);
		this.count_updateDurability = 0;
		this.count_updateBattery = 0;
	}

	@Override
	public boolean isUsable() {
		return true;
	}

	@Override
	public void updateDurability() {
		this.count_updateDurability++;
	}

	@Override
	public void updateBatteryAux() {
		this.count_updateBattery++;
	}

	@Override
	public void reactToChanges() {
		
	}

}
