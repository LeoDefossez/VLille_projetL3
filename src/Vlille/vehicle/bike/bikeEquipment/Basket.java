package Vlille.vehicle.bike.bikeEquipment;

import Vlille.vehicle.Bike;
import Vlille.vehicle.bike.BikeEquipment;

/**
 * Basket class
 * Represent the Basket a bike can be equipped with
 */
public class Basket extends BikeEquipment {
	
	/**
	 * constructor a Basket, which is a decorator of bike
	 * @param bike, the bike which is equipped with the Basket
	 */
	protected Basket(Bike bike) {
		super(bike);
	}
	
	
	@Override
	public String vehicleSpecificity() {
		return super.vehicleSpecificity() + ", equipped with a Basket";
	}
}
