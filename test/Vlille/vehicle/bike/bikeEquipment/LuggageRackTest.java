package Vlille.vehicle.bike.bikeEquipment;

import Vlille.vehicle.Bike;
import Vlille.vehicle.bike.BikeEquipmentTest;

public class LuggageRackTest extends BikeEquipmentTest {

	@Override
	public Bike createEquipment(Bike v) {
		// TODO Auto-generated method stub
		return new LuggageRack(v);
	}

}
