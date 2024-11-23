package Vlille.vehicle.vehicleState.vehicleUnusableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.VehicleUnusableState;

/**
 * VehicleMaintenanceState class
 * Represent the state of vehicle that has been put to maintenance
 */
public class VehicleMaintenanceState extends VehicleUnusableState {
	
	/**
	 * Constructor of VehicleMaintenanceState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleMaintenanceState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleMaintenanceState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleMaintenanceState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle);
		this.observers = observers;
	}
	
	@Override
	public  void reactToChanges() {
		for (VehicleStateObserver obs : observers) {
			obs.reactToMaintenanceState(this.vehicle);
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
		if (!(o instanceof VehicleMaintenanceState)) {
			return false;
		}
		VehicleMaintenanceState v = (VehicleMaintenanceState) o;
		return this.vehicle == v.getVehicle();
	}

}
