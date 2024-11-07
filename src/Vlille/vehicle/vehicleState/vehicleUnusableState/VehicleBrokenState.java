package Vlille.vehicle.vehicleState.vehicleUnusableState;

import Vlille.Vehicle;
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
