package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;

public abstract class VehicleUnusableState extends VehicleState {
	
	/**
	 * constructor of VehicleUnusableState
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
