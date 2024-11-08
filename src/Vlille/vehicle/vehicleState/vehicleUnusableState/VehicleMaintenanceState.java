package Vlille.vehicle.vehicleState.vehicleUnusableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.VehicleUnusableState;

public class VehicleMaintenanceState extends VehicleUnusableState {
	
	/**
	 * Constructor of VehicleMaintenanceState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleMaintenanceState(Vehicle vehicle) {
		super(vehicle);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * constructor of VehicleMaintenanceState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleMaintenanceState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle, observers);
		//TODO
	}

	@Override
	public void updateDurability() {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateBatteryAux() {
		// TODO Auto-generated method stub

	}
	
	@Override
	public boolean equals(Object o) {
		return false;
		//TODO
	}

}
