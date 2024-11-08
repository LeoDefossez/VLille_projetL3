package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.actor.vehicleEmplacement.AbstractEmplacement;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * ALLInOneEmplacement class
 * Represent an Emplacement with that can apply a lot of effects on vehicles
 * Like recharging electrical vehicles
 */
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
