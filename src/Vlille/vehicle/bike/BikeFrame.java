package Vlille.vehicle.bike;

import Vlille.vehicle.Bike;
import Vlille.vehicle.VehicleState;

public abstract class BikeFrame implements Bike {
	
	/**
	 * the durability max of the Bike
	 */
	protected int max_durability;
	/**
	 * the current durability of the Bike
	 */
	protected int durability;
	/**
	 * the current State of the Bike
	 */
	protected VehicleState state;
	
	
	/**
	 * Constructor of BikeFrame.
	 * Initializes the BikeFrame with the specified maximum durability.
	 * The current durability is set to the maximum durability
	 * And the initialize it's state with a functional state common between all vehicle .
	 * 
	 * @param max_dura the maximum durability of the vehicle
	 */
	protected BikeFrame(int max_dura) {
		//TODO
	}
	
	@Override
	public boolean isUsable() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		// TODO Auto-generated method stub

	} 
	
	@Override
	public VehicleState getVehicleState() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setDurability(int durability) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getMaxDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

}
