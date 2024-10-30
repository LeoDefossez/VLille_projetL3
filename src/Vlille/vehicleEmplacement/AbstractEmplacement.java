package Vlille.vehicleEmplacement;

import Vlille.Vehicle;
import Vlille.VehicleEmplacement;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public abstract class AbstractEmplacement implements VehicleEmplacement {
	
	/**
	 * the current vehicle in the emplacement
	 */
	protected Vehicle vehicle;
	
	/**
	 * constructor of AbstractEmplacement
	 */
	protected AbstractEmplacement() {
		//TODO
	}
	
	
	@Override
	public int actOnVehicle(Vehicle v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVehicle(Vehicle v) throws IllegalStateException{
		// TODO Auto-generated method stub
	}

	@Override
	public Vehicle removeVehicle() throws IllegalStateException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Vehicle getVehicle() {
		// TODO Auto-generated method stub
		return null;
	}

}
