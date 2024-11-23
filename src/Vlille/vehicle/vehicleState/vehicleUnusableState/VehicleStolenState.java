package Vlille.vehicle.vehicleState.vehicleUnusableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.VehicleUnusableState;

/**
 * VehicleStolenState class
 * Represent the state of vehicle that has been stolen
 */
public class VehicleStolenState extends VehicleUnusableState {

	/**
	 * Constructor of VehicleStolenState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleStolenState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleStolenState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleStolenState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle);
		this.observers = observers;
	}
	
	@Override
	public  void reactToChanges() {
		for (VehicleStateObserver obs : observers) {
			obs.reactToStolenState(this.vehicle);
		}
	}

	@Override
	public void updateDurability() {
		// Nothing

	}

	@Override
	public void updateBatteryAux() {
		// Nothing

	}
	
	@Override
	public boolean equals(Object o) {
		if (!(o instanceof VehicleStolenState)) {
			return false;
		}
		VehicleStolenState v = (VehicleStolenState) o;
		return this.vehicle == v.getVehicle();
	}

}
