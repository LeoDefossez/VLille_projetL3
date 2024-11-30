package Vlille.vehicleState.vehicleStateContainer;

import Vlille.Vehicle;
import Vlille.vehicleState.VehicleStateContainer;

/**
 * container of electrical vehicles states
 */
public class ElectricalVehicleStateContainer extends VehicleStateContainer {
	
	/**
	 * constructor of ElectricalVehicleStateContainer
	 * @param v the vehicle the state describe
	 */
	public ElectricalVehicleStateContainer(Vehicle v) {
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
		if(! (o instanceof ElectricalVehicleStateContainer)) {
			return false;
		}
		return true;
	}

}
