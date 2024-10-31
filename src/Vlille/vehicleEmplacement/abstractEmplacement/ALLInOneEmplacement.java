package Vlille.vehicleEmplacement.abstractEmplacement;

import Vlille.Vehicle;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.vehicleEmplacement.AbstractEmplacement;

public class ALLInOneEmplacement extends AbstractEmplacement {
	
	/**
	 * constructor of ALLInOneEmplacement
	 */
	public ALLInOneEmplacement() {
		super();
	}
	

	@Override
	public int actOnVehicle(ElectricalBike v) {
		int efficiency = 10;
		v.setBattery(v.getBattery() + efficiency);
		return (int) (Math.ceil((v.getMaxBattery() - v.getBattery())/efficiency));
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		return 0;
	}
}
