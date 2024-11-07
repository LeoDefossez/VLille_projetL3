package Vlille;

import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * Worker interface
 * Giving a range of different methods applicable on all Workers
 */
public interface Worker {
	
	/**
	 * apply the action of the worker on the Vehicle, with a visitor pattern
	 * @param v the vehicle to work on 
	 * @return the number of period remaining to finish the work
	 */
	public int actOnVehicle(Vehicle v);
	
	/**
	 * apply the action of the worker on the ElectricalBike
	 * @param v the vehicle to work on 
	 * @return the number of period remaining to finish the work
	 */
	public int actOnVehicle(ElectricalBike v);
	
	/**
	 * apply the action of the worker on the ClassicalBike
	 * @param v the vehicle to work on 
	 * @return the number of period remaining to finish the work
	 */
	public int actOnVehicle(ClassicalBike v);
}
