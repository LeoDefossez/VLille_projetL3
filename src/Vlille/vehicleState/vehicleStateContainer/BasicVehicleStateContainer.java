package Vlille.vehicleState.vehicleStateContainer;

import Vlille.Vehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.electricalVehicleState.DischargedVehicleState;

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
		// TODO Auto-generated constructor stub
	}

	@Override
	public void use(int nbPeriod) {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateDurability() {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateBattery() {
		// TODO Auto-generated method stub

	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof BasicVehicleStateContainer)) {
			return false;
		}
		return true;
	}

}
