package Vlille.actor;

import Vlille.Actor;
import Vlille.Vehicle;

/**
 * VehicleEmplacement interface
 * Giving a range of different methods applicable on all VehicleEmplacements
 */
public interface VehicleEmplacement extends Actor{
	
	/**
	 * apply the action of the emplacement on the Vehicle stored if containing a vehicle
	 * @return the number of period remaining to finish the act
	 */
	public int actOnVehicle();
	
	
	/**
	 * set the current vehicle in the emplacement
	 * @param v the vehicle to put in the emplacement 
	 * @throws IllegalStateException if there is already a vehicle in the emplacement
	 */
	public void setVehicle(Vehicle v) throws IllegalStateException;
		
	/**
	 * remove and get the vehicle in the emplacement 
	 * @return the current vehicle in the emplacement 
	 * @throws IllegalStateException if there is no vehicle in the emplacement
	 */
	public Vehicle removeVehicle() throws IllegalStateException;
	
	/**
	 * get the vehicle in the emplacement, null if the emplacement is empty
	 * @return the current vehicle in the emplacement 
	 */
	public Vehicle getVehicle();
	
	/**
	 * Returns true iff the emplacement contain a vehicle
	 * @return true iff the emplacement contain a vehicle
	 */
	public Boolean isUsed();
}
