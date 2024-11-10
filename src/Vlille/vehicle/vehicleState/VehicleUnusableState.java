package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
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
	
	@Override
	public boolean isUsable() {
		return false;
	}

}
