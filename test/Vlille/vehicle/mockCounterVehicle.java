package Vlille.vehicle;

import Vlille.Vehicle;
import Vlille.actor.Worker;

public class mockCounterVehicle implements Vehicle{
	
	public int count_accept;
	
	public mockCounterVehicle(){
		count_accept = 0;
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		
	}

	@Override
	public int acceptWorker(Worker worker) {
		count_accept++;
		return 0;
	}

	@Override
	public VehicleState getVehicleState() {
		return null;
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
		// Nothing
	}
	
}