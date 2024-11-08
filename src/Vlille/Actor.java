package Vlille;

import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * Actor interface
 * Giving a range of different methods applicable on all Actors
 */
public interface Actor {
	
	/**
	 * apply the action of the actor on the Vehicle, with a visitor pattern
	 * @param v the vehicle to act on 
	 * @return the number of period remaining to finish the act
	 */
	public int actOnVehicle(Vehicle v);
	
	/**
	 * apply the action of the actor on the ElectricalBike
	 * @param v the vehicle to act on 
	 * @return the number of period remaining to finish the act
	 */
	public int actOnVehicle(ElectricalBike v);
	
	/**
	 * apply the action of the actor on the ClassicalBike
	 * @param v the vehicle to act on 
	 * @return the number of period remaining to finish the act
	 */
	public int actOnVehicle(ClassicalBike v);
}
