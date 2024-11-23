package Vlille.vehicle.vehicleState.vehicleUsableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.vehicleState.VehicleUsableState;

/**
 * VehicleNormalState class
 * Represent the state of an vehicle with no current problem
 */
public class VehicleNormalState extends VehicleUsableState {
	
	/**
	 * Constructor of VehicleNormalState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleNormalState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleNormalState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleNormalState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle);
		this.observers = observers;
	}
	
	@Override
	public void reactToChanges() {
		for (VehicleStateObserver obs : observers) {
			obs.reactToNormalState(this.vehicle);
		}
	}

	@Override
	public void updateDurability() {
		if(this.vehicle.getDurability() == 0) {
			this.changeToBrokenState();
		}
	}

	@Override
	public void updateBatteryAux(){
		ElectricalVehicle v =(ElectricalVehicle) this.vehicle;
		if(v.getBattery() == 0) {
			this.changeToDischargedState();
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if (!(o instanceof VehicleNormalState)) {
			return false;
		}
		VehicleNormalState v = (VehicleNormalState) o;
		return this.vehicle == v.getVehicle();
		
	}

}
