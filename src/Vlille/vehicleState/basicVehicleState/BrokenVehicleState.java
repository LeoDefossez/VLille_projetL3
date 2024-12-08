package Vlille.vehicleState.basicVehicleState;

import java.util.ArrayList;
import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicleState.BasicVehicleState;

/**
 * MaintenanceVehicleState class
 */
public class BrokenVehicleState implements BasicVehicleState {
	
	/**
	 * the vehicle that the state describe
	 */
	protected Vehicle vehicle;
	
	/**
	 * all the observers on this state
	 */
	protected List<VehicleStateObserver> observers;
	
	/**
	 * constructor of BrokenVehicleState
	 * @param v the vehicle the state describe
	 */
	public BrokenVehicleState(Vehicle v) {
		this.vehicle = v;
		this.observers = new ArrayList<>();
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		//Nothing
	}

	@Override
	public void updateDurability() {
		if(this.vehicle.getDurability() == this.vehicle.getMaxDurability()) {
			this.vehicle.getVehicleState().removeState(this);
		}
	}

	@Override
	public void updateBattery() {
		//Nothing
	}

	@Override
	public Vehicle getVehicle() {
		return this.vehicle;
	}

	@Override
	public void addObserver(VehicleStateObserver obs) {
		this.observers.add(obs);
	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		return this.observers;
	}

	@Override
	public void reactToAdd() {
		for(VehicleStateObserver obs : this.observers) {
			obs.reactToAddBrokenState(vehicle);
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof BrokenVehicleState)) {
			return false;
		}
		return true;
	}

}
