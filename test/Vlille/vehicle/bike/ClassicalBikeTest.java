package Vlille.vehicle.bike;

import Vlille.Vehicle;

class ClassicalBikeTest extends BikeFrameTest {


	@Override
	public Vehicle createVehicle() {
		return new ClassicalBike();
	}

}
