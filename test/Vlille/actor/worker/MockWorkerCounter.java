package Vlille.actor.worker;

import Vlille.Vehicle;
import Vlille.actor.Worker;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public class MockWorkerCounter implements Worker {
	
	private int count_vehicle;
	private int count_subClasses;
	
	
	public MockWorkerCounter() {
		this.set_count_to_zero();
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		this.count_vehicle++;
		return 0;
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		this.count_subClasses++;
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		this.count_subClasses++;
		return 0;
	}
	
	public int get_count_vehicle() {
		return this.count_vehicle;
	}
	
	public int get_count_subClasses() {
		return this.count_subClasses;
	}
	
	public void set_count_to_zero() {
		this.count_vehicle = 0;
		this.count_subClasses = 0;
	}

}
