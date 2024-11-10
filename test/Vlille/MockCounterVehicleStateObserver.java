package Vlille;

public class MockCounterVehicleStateObserver implements VehicleStateObserver {
	
	public int count_normal;
	public int count_discharged;
	public int count_broken;
	public int count_maintenance;
	public int count_stolen;
	
	public MockCounterVehicleStateObserver() {
		this.count_normal = 0;
		this.count_discharged = 0;
		this.count_broken = 0;
		this.count_maintenance = 0;
		this.count_stolen = 0;
	}
	
	@Override
	public void reactToNormalState(Vehicle vehicle) {
		this.count_normal++;
	}

	@Override
	public void reactToDischargedState(Vehicle vehicle) {
		this.count_discharged++;
	}

	@Override
	public void reactToBrokenState(Vehicle vehicle) {
		this.count_broken++;
	}
	
	@Override
	public void reactToMaintenanceState(Vehicle vehicle) {
		this.count_maintenance++;
	}

	@Override
	public void reactToStolenState(Vehicle vehicle) {
		this.count_stolen++;
	}



}
