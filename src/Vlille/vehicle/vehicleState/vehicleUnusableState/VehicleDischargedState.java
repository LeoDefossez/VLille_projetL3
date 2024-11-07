package Vlille.vehicle.vehicleState.vehicleUnusableState;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.vehicleState.VehicleUnusableState;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;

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

	@Override
	public void updateDurability() {
		//Nothing
	}

	@Override
	public void updateBatteryAux(){
		ElectricalVehicle v =(ElectricalVehicle) this.vehicle;
		if(v.getBattery() > 0) {
			v.setVehicleState(new VehicleNormalState(v));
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
