package Vlille.vehicle.bike.bikeEquipment;

import Vlille.vehicle.Bike;
import Vlille.vehicle.bike.BikeEquipmentTest;

class BasketTest extends BikeEquipmentTest {

	@Override
	public Bike createEquipment(Bike v) {
		return new Basket(v);
	}

}
