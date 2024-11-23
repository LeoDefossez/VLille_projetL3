package Vlille.vehicle.vehicleState.vehicleUnusableState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.vehicleState.VehicleUnusableState;

/**
 * VehicleDischargedState class
 * Represent the state of an electrical vehicle with no battery left
 */
public class VehicleDischargedState extends VehicleUnusableState {
	
	/**
	 * Constructor of VehicleDichargedState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleDischargedState(Vehicle vehicle) {
		super(vehicle);
	}
	
	/**
	 * constructor of VehicleDischargedState
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	public VehicleDischargedState(Vehicle vehicle, List<VehicleStateObserver> observers){
		super(vehicle);
		this.observers = observers;
	}
	
	@Override
	public  void reactToChanges() {
		for (VehicleStateObserver obs : observers) {
			obs.reactToDischargedState(this.vehicle);
		}
	}

	@Override
	public void updateDurability() {
		//Nothing
	}

	@Override
	public void updateBatteryAux(){
		ElectricalVehicle v =(ElectricalVehicle) this.vehicle;
		if(v.getBattery() > 0) {
			this.changeToNormalState();
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if (!(o instanceof VehicleDischargedState)) {
			return false;
		}
		VehicleDischargedState v = (VehicleDischargedState) o;
		return this.vehicle == v.getVehicle();
		
	}
}
