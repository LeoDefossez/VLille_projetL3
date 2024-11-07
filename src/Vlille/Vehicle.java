package Vlille;

import Vlille.vehicle.VehicleState;

/**
 * Vehicle interface
 * Giving a range of different methods applicable on all vehicles
 */
public interface Vehicle {
	
	/**
	 * Returns true if the Vehicle is usable, false otherwise.
	 * @return True if the Vehicle is usable, False otherwise
	 */
	public boolean isUsable();
	
	/**
	 * apply the effect of the Vehicle being used, over a certain period of time
	 * being used can affect the state of the Vehicle 
	 * @param nbPeriod the number of period the Vehicle has been used
	 * @throws IllegalArgumentException when the period given is zero or negative
	 * @throws IllegalStateException if the vehicle is unusable
	 */
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException;
	
	/**
	 * permit the actor to know dynamically what is the exact class of the Vehicle 
	 * @param worker, the actor that need to perform an action on the vehicle
	 * @return the number of period of work remaining on the vehicle
	 */
	public int acceptWorker(Worker worker);
	
	/**
	 * Returns the current state of the Vehicle
	 * @return the current state of the Vehicle
	 */
	public VehicleState getVehicleState();
	
	/**
	 * set a new current state of the Vehicle
	 * @param s the new current state of the Vehicle
	 * @throws IllegalArgumentException if the vehicle in the given state isn't the current vehicle
	 */
	public void setVehicleState(VehicleState s) throws IllegalArgumentException;
	
	/**
	 * Returns a string describing the specific characteristics or features of the Vehicle.
	 * @return a string describing the Vehicle's specificity
	 */
	public String vehicleSpecificity();
	
	
	/**
	 * Returns the current durability of the Vehicle.
	 * @return the current durability of the Vehicle
	 */
	public int getDurability();
	
	/**
	 * Sets the durability of the Vehicle, with a minimum of zero.
	 * @param durability the new durability of the Vehicle
	 */
	public void setDurability(int durability);
	
	/**
	 * Returns the maximum durability the Vehicle can have when it is in perfect condition.
	 * The durability max should be strictly positive
	 * @return the maximum durability of the Vehicle
	 */
	public int getMaxDurability();
	
	/**
	 * tell if the given vehicle decorate the vehicle or is the vehicle itself
	 * @param vehicle the vehicle that is maybe decorated by "this"
	 * @return true if the given vehicle decorate the vehicle or is the vehicle itself
	 */
	public boolean isDecoration(Vehicle vehicle);
	
}
