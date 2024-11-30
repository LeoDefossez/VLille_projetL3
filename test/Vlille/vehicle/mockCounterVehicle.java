package Vlille.vehicle;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.vehicleStateContainer.BasicVehicleStateContainer;

public class mockCounterVehicle implements Vehicle{
	
	public int count_accept;
	public int number_period_used;
	private VehicleStateContainer state;
	
	public mockCounterVehicle(){
		count_accept = 0;
		number_period_used =0;
		
		state = new BasicVehicleStateContainer(this);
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
	public VehicleStateContainer getVehicleState() {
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
	public int getId() {
		return 0;
	}

	@Override
	public void steal() {
		// TODO Auto-generated method stub
		
	}
	
}