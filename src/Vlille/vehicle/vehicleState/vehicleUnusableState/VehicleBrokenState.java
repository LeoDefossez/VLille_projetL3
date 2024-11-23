package Vlille.vehicle.vehicleState.vehicleUnusableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.VehicleUnusableState;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;

/**
 * VehicleBrokenState class
 * Represent the state of a vehicle with no durability left
 */
public class VehicleBrokenState extends VehicleUnusableState {
	
	/**
	 * Constructor of VehicleBrokenState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleBrokenState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleBrokenState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleBrokenState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle);
		this.observers = observers;
	}
	
	@Override
	public  void reactToChanges() {
		for (VehicleStateObserver obs : this.observers) {
			obs.reactToBrokenState(this.vehicle);
		}
	}

	@Override
	public void updateDurability() {
		if(this.vehicle.getDurability() > 0) {
			this.vehicle.setVehicleState(new VehicleNormalState(this.vehicle));
		}
	}

	@Override
	public void updateBatteryAux() {
		//Nothing
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof VehicleBrokenState)) {
			return false;
		}
		VehicleBrokenState v = (VehicleBrokenState) o;
		return this.vehicle == v.getVehicle();
		
	}
	
}
