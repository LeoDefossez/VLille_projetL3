package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.actor.vehicleEmplacement.AbstractEmplacement;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public class MockEmplacement extends AbstractEmplacement {
	
	public MockEmplacement() {
		super();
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

}
