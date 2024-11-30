package Vlille;

public class MockCounterVehicleStateObserver implements VehicleStateObserver {
	
	public int count_discharged;
	public int count_broken;
	public int count_stolen;
	
	public MockCounterVehicleStateObserver() {
		this.count_discharged = 0;
		this.count_broken = 0;
		this.count_stolen = 0;
	}

	@Override
	public void reactToAddDischargedState(Vehicle vehicle) {
		this.count_discharged++;
	}

	@Override
	public void reactToAddBrokenState(Vehicle vehicle) {
		this.count_broken++;
	}
	

	@Override
	public void reactToAddStolenState(Vehicle vehicle) {
		this.count_stolen++;
	}

	@Override
	public void reactToAddMaintenanceState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}



}
