package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.VehicleState;

public class VehicleDischargedState extends VehicleState {
	
	/**
	 * Constructor of VehicleDichargedState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleDischargedState(Vehicle vehicle) {
		super(vehicle);
	}

	@Override
	public boolean isUsable() {
		return false;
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

}
