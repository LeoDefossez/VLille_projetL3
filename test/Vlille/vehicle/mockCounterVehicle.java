package Vlille.vehicle;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;

public class mockCounterVehicle implements Vehicle{
	
	public int count_accept;
	public int number_period_used;
	private VehicleState state;
	
	public mockCounterVehicle(){
		count_accept = 0;
		number_period_used =0;
		state = new VehicleNormalState(this);
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		number_period_used += nbPeriod;
	}

	@Override
	public int acceptActor(Actor actor) {
		count_accept++;
		return 0;
	}

	@Override
	public VehicleState getVehicleState() {
		return state;
	}

	@Override
	public String vehicleSpecificity() {
		return null;
	}

	@Override
	public int getDurability() {
		return 0;
	}

	@Override
	public void setDurability(int durability) {
	}

	@Override
	public int getMaxDurability() {
		return 0;
	}

	@Override
	public void setVehicleState(VehicleState s) throws IllegalArgumentException {
		this.state = s;
	}

	@Override
	public int getId() {
		return 0;
	}
	
}