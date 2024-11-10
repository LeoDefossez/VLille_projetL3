package Vlille.vehicle.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.VehicleState;

/**
 * VehicleUnusableState class
 * Giving the common behavior between all unusable States
 */
public abstract class VehicleUnusableState extends VehicleState {
	
	/**
	 * constructor of VehicleUnusableState
	 * An UnusableState should not change itself to another unusable state
	 * @param vehicle the vehicle the state related to
	 */
	protected VehicleUnusableState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleUnusableState
	 * An UnusableState should not change itself to another unusable state
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	protected VehicleUnusableState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle, observers);
		//TODO
	}

	@Override
	public boolean isUsable() {
		return false;
	}

}
