package Vlille.vehicle;

import Vlille.Vehicle;

/**
 * Bike interface
 * Giving a range of different methods applicable on all Bikes
 */
public interface Bike extends Vehicle {
	
	/**
	 * tell if the given vehicle decorate the vehicle or is the vehicle itself
	 * @param bike the vehicle that is maybe decorated by "this"
	 * @return true if the given vehicle decorate the vehicle or is the vehicle itself
	 */
	public boolean isDecoration(Bike bike);
}
