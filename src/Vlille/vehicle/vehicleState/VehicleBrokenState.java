package Vlille.vehicle.vehicleState;

import Vlille.Vehicle;
import Vlille.vehicle.VehicleState;

public class VehicleBrokenState extends VehicleState {
	
	/**
	 * Constructor of VehicleBrokenState
	 * @param vehicle, the vehicle the state is related to
	 */
	protected VehicleBrokenState(Vehicle vehicle) {
		super(vehicle);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean isUsable() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException{
		// TODO Auto-generated method stub

	}

	@Override
	public void setDurability(int durability) {
		// TODO Auto-generated method stub

	}

	@Override
	public void setBattery(int battery) throws IllegalStateException {
		// TODO Auto-generated method stub

	}

	
}
