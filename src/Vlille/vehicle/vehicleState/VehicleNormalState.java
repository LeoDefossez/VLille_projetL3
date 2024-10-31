package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.VehicleState;

public class VehicleNormalState extends VehicleState {
	
	/**
	 * Constructor of VehicleNormalState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleNormalState(Vehicle vehicle) {
		super(vehicle);
	}

	@Override
	public boolean isUsable() {
		return true;
	}

	@Override
	public void updateDurability() {
		if(this.vehicle.getDurability() == 0) {
			this.vehicle.setVehicleState(new VehicleBrokenState(this.vehicle));
		}
	}

	@Override
	public void updateBatteryAux(){
		ElectricalVehicle v =(ElectricalVehicle) this.vehicle;
		if(v.getBattery() == 0) {
			v.setVehicleState(new VehicleDischargedState(v));
		}
	}

}
