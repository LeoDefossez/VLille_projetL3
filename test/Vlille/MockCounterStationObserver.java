package Vlille;

public class MockCounterStationObserver implements StationObserver {
	
	public int count_add;
	public int count_remove;
	
	public MockCounterStationObserver() {
		super();
		this.count_add = 0;
		this.count_remove = 0;
	}
	
	@Override
	public void ReactToAddVehicleStation(RentalStation station, Vehicle vehicle) {
		this.count_add++;
	}

	@Override
	public void ReactToRemoveVehicleStation(RentalStation station, Vehicle vehicle) {
		this.count_remove++;
	}

}
