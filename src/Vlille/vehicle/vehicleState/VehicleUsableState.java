package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;
	
/**
 * VehicleUsableState class
 * Giving the common behavior between all usable States
 */
public abstract class VehicleUsableState extends VehicleState {

	/**
	 * constructor of VehicleUsableState
	 * @param vehicle the vehicle the state related to
	 */
	protected VehicleUsableState(Vehicle vehicle) {
		super(vehicle);
	}
	
	@Override
	public boolean isUsable() {
		return true;
	}

}
