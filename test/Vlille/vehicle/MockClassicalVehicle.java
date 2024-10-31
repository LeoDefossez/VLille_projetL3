package Vlille.vehicle;

import Vlille.Vehicle;
import Vlille.Worker;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;

public class MockClassicalVehicle implements Vehicle {

	private VehicleState state;
	private int dura;
	
	public MockClassicalVehicle() {
		dura = 5;
		state = new VehicleNormalState(this);
	}
	
	@Override
	public boolean isUsable() {
		return this.state.isUsable();
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		this.state.use(nbPeriod);
	}

	@Override
	public void acceptWorker(Worker worker) {
		//nothing
	}

	@Override
	public VehicleState getVehicleState() {
		return this.state;
	}

	@Override
	public String vehicleSpecificity() {
		return "";
	}

	@Override
	public int getDurability() {
		return dura;
	}

	@Override
	public void setDurability(int durability) {
		this.dura = durability;
	}

	@Override
	public int getMaxDurability() {
		return 5;
	}

	@Override
	public void setVehicleState(VehicleState s) throws IllegalArgumentException {
		// Nothing
	}

	@Override
	public boolean isDecoration(Vehicle vehicle) {
		return this == vehicle;
	}

}
