package Vlille.vehicle.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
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
	
	/**
	 * constructor of VehicleUsableState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	protected VehicleUsableState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle, observers);
		//TODO
	}

	@Override
	public boolean isUsable() {
		return true;
	}

}
