package Vlille.vehicle.vehicleState.vehicleUsableState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;

public class MockCounterVehicleState extends VehicleState{

	public int count_updateDurability;
	public int count_updateBattery;
	
	public MockCounterVehicleState(Vehicle vehicle) {
		super(vehicle);
		this.set_count_to_zero();
	}

	private void set_count_to_zero() {
		this.count_updateBattery = 0;
		this.count_updateDurability = 0;
	}

	@Override
	public boolean isUsable() {
		return true;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		//Nothing
	}

	@Override
	public void updateDurability() {
		this.count_updateDurability += 1;
	}

	@Override
	public void updateBattery() throws IllegalStateException {
		this.count_updateBattery += 1;
		
	}

	@Override
	public void updateBatteryAux() {
		// Nothing
	}
	
	public int get_count_updateDurability() {
		return this.count_updateDurability ;
	}
	
	public int get_count_updateBattery() {
		return this.count_updateBattery ;
	}

	@Override
	public void reactToChanges() {
	}
	
}