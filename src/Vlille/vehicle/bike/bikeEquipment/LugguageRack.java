package Vlille.vehicle.bike.bikeEquipment;

import Vlille.vehicle.Bike;
import Vlille.vehicle.bike.BikeEquipment;

public class LugguageRack extends BikeEquipment {
	
	/**
	 * constructor a LugguageRack, which is a decorator of bike
	 * @param bike, the bike which is equipped with the LugguageRack
	 */
	protected LugguageRack(Bike bike) {
		super(bike);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String vehicleSpecificity() {
		// TODO Auto-generated method stub
		return null;
	}

}
