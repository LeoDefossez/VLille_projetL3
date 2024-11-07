package Vlille.vehicle;

import Vlille.Vehicle;

/**
 * ElectricalVehicle interface
 * Giving a range of different methods applicable on all ElectricalVehicles
 */
public interface ElectricalVehicle extends Vehicle {
	
	/**
	 * Returns the current battery of the Vehicle
	 * @return the current battery of the Vehicle
	 */
	public int getBattery();
	
	/**
	 * Returns the max battery of the Vehicle
	 * @return the max battery of the Vehicle
	 */
	public int getMaxBattery();
	
	/**
	 * set the battery to the given number, with a minimum of zero
	 * @param battery, the new battery of the Vehicle
	 */
	public void setBattery(int battery);
	
}
