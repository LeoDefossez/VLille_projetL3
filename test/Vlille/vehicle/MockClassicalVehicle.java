package Vlille.vehicle;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.vehicleStateContainer.BasicVehicleStateContainer;

public class MockClassicalVehicle implements Vehicle {

	private VehicleStateContainer state;
	private int dura;
	
	public MockClassicalVehicle() {
		dura = 5;
		state = new BasicVehicleStateContainer(this);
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
	public VehicleStateContainer getVehicleState() {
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
	public int getId() {
		return 0;
	}

	@Override
	public void steal() {
		// TODO Auto-generated method stub
		
	}

}
