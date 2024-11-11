package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.actor.vehicleEmplacement.AbstractEmplacement;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public class MockCounterEmplacement extends AbstractEmplacement {
	
	public int count_actOn;
	
	public MockCounterEmplacement() {
		super();
		this.count_actOn = 0;
	}
	
	public int actOnVehicle() {
		this.count_actOn ++;
		return 0;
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
