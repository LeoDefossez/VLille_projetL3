package Vlille.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.VehicleStateObserver;

public class MockCounterVehicleState implements VehicleState {
	
	public int count_updateDurability;
	public int count_updateBattery;
	
	private Vehicle v;
	
	public MockCounterVehicleState(Vehicle v) {
		this.v = v;
		this.count_updateDurability = 0;
		this.count_updateBattery = 0;
	}
	
	@Override
	public boolean isUsable() {
		return true;
	}

	@Override
	public void use(int nbPeriod) {

	}

	@Override
	public void updateDurability() {
		this.count_updateDurability++;
	}

	@Override
	public void updateBattery() {
		this.count_updateBattery++;
	}

	@Override
	public Vehicle getVehicle() {
		return v;
	}

	@Override
	public void addObserver(VehicleStateObserver obs) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void reactToAdd() {
		// TODO Auto-generated method stub
		
	}

}
