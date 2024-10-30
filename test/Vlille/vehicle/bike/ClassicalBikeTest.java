package Vlille.vehicle.bike;

import Vlille.Vehicle;

class ClassicalBikeTest extends BikeFrameTest {


	@Override
	public Vehicle createUsableVehicle() {
		return new ClassicalBike();
	}

}
