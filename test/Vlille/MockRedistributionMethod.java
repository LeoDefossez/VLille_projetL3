package Vlille;

import java.util.List;

public class MockReallocationMethod implements RedistributionMethod {
	
	int count_reallocate;
	
	public MockReallocationMethod() {
		this.count_reallocate = 0;
	}
	
	@Override
	public void redistributeVehicles(List<RentalStation> l) {
		this.count_reallocate++;

	}

	@Override
	public void insertVehicle(Vehicle vehicle, List<RentalStation> l) {
		// Nothing
	}

}
