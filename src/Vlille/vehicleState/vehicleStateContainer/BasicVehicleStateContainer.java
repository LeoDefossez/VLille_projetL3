package Vlille.vehicleState.vehicleStateContainer;

import Vlille.Vehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.basicVehicleState.BrokenVehicleState;

/**
 * container of basic vehicles states
 */
public class BasicVehicleStateContainer extends VehicleStateContainer {
	
	/**
	 * constructor of BasicVehicleStateContainer
	 * @param v the vehicle the state describe
	 */
	public BasicVehicleStateContainer(Vehicle v) {
		super(v);
	}

	@Override
	public void use(int nbPeriod) {
		super.use(nbPeriod);
		this.vehicle.setDurability(this.vehicle.getDurability() - nbPeriod);
	}

	@Override
	public void updateDurability() {
		super.updateDurability();
		if(this.vehicle.getDurability() == 0) {
			this.vehicle.getVehicleState().addState(new BrokenVehicleState(this.vehicle));
		}
	}

	@Override
	public void updateBattery() {
		super.updateBattery();
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof BasicVehicleStateContainer)) {
			return false;
		}
		return true;
	}

}
