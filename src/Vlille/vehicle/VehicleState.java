package Vlille.vehicle;

import Vlille.Vehicle;

public abstract class VehicleState {
	
	/**
	 * the vehicle the state is related to
	 */
	protected Vehicle vehicle;
	
	
	
	/**
	 * Constructor of VehicleState
	 * @param vehicle, the vehicle the state is related to
	 */
	protected VehicleState(Vehicle vehicle ){
		this.vehicle = vehicle ;
	}
	
	
	/**
	 * Returns True iff the state of the vehicle permit the Vehicle to be used
	 * @return True iff the state of the vehicle permit the Vehicle to be used
	 */
	public abstract boolean isUsable();
	
	/**
	 * apply the effect of being used to the vehicle
	 * @param nbPeriod the number of period the vehicle has been used
	 */
	public abstract void use(int nbPeriod);
	
	
	/**
	 * set the new durability value of the vehicle
	 * @param durability, the new durability value of the vehicle
	 */
	public abstract void setDurability(int durability);
	
	/**
	 * set the new battery value of the vehicle
	 * @param battery, the new battery value of the vehicle
	 */
	public abstract void setBattery(int battery);
	
}
