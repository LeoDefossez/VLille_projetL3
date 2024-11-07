package Vlille.vehicle.bike.bikeEquipment;

import Vlille.vehicle.Bike;
import Vlille.vehicle.bike.BikeEquipment;

/**
 * LuggageRack class
 * Represent the LuggageRack a bike can be equipped with
 */
public class LuggageRack extends BikeEquipment {
	
	/**
	 * constructor a LugguageRack, which is a decorator of bike
	 * @param bike, the bike which is equipped with the LugguageRack
	 */
	protected LuggageRack(Bike bike) {
		super(bike);
	}
	
	@Override
	public String vehicleSpecificity() {
		return super.vehicleSpecificity() + ", equipped with a LuggageRack";
	}

}
