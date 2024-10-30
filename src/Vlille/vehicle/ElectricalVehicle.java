package Vlille.vehicle;

import Vlille.Vehicle;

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
	 * set the battery to the given number
	 * @param battery, the discharges applied to the Vehicle
	 */
	public void setBattery(int battery);
	
}
