package Vlille.vehicle;

import Vlille.Actor;
import Vlille.Vehicle;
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
	public int acceptActor(Actor actor) {
		return 0;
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
	public int getId() {
		return 0;
	}

}
