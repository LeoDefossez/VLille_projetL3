package Vlille.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.VehicleStateObserver;

public class MockUnusableVehicleState implements VehicleState {
	
	public int count_AddObserver;
	public int count_use;
	
	
	public MockUnusableVehicleState() {
		this.count_AddObserver = 0;
		this.count_use = 0;
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		this.count_use++;
	}

	@Override
	public void updateDurability() {
	}

	@Override
	public void updateBattery() {
	}

	@Override
	public Vehicle getVehicle() {
		return null;
	}

	@Override
	public void addObserver(VehicleStateObserver obs) {
		this.count_AddObserver ++;
	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		return null;
	}

}
