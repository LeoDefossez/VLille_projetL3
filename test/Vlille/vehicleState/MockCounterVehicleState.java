package Vlille.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.VehicleStateObserver;

public class MockCounterVehicleState implements VehicleState {
	
	public int count_updateDurability;
	public int count_updateBattery;
	
	public int count_AddObserver;
	public int count_use;
	public int count_reactTo;
	
	private Vehicle v;
	
	public MockCounterVehicleState(Vehicle v) {
		this.v = v;
		this.count_updateDurability = 0;
		this.count_updateBattery = 0;
		
		this.count_AddObserver = 0;
		this.count_use = 0;
		this.count_reactTo = 0;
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
		this.count_AddObserver++;

	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void reactToAdd() {
		this.count_reactTo ++;
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof MockCounterVehicleState)) {
			return false;
		}
		return true;
	}

}
