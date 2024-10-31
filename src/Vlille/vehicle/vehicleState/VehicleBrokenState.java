package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;

public class VehicleBrokenState extends VehicleState {
	
	/**
	 * Constructor of VehicleBrokenState
	 * @param vehicle, the vehicle the state is related to
	 */
	public VehicleBrokenState(Vehicle vehicle) {
		super(vehicle);
	}

	@Override
	public boolean isUsable() {
		return false;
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


	
}
