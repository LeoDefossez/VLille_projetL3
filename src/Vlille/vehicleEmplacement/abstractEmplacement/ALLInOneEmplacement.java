package Vlille.vehicleEmplacement.abstractEmplacement;

import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.vehicleEmplacement.AbstractEmplacement;

public class ALLInOneEmplacement extends AbstractEmplacement {
	
	/**
	 * constructor of ALLInOneEmplacement
	 */
	public ALLInOneEmplacement() {
		//TODO
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Boolean isUsed() {
		// TODO Auto-generated method stub
		return null;
	}
}
