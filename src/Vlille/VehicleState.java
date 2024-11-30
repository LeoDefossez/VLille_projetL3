package Vlille;

import java.util.List;

/**
 * Vehicle State interface
 * defines the state of a vehicle
 */
public interface VehicleState {
	
	/**
	 * Returns true iff the state permit the vehicle to be used
	 * @return true iff the state permit the vehicle to be used
	 */
	public boolean isUsable();
	
	/**
	 * apply the effect of being used on the vehicle
	 * @param nbPeriod, the number of period the vehicle has been used
	 */
	public void use(int nbPeriod);
	
	/**
	 * react to an update of durability of the vehicle
	 */
	public void updateDurability();
	
	/**
	 * react to an battery of durability of the vehicle
	 */
	public void updateBattery();
	
	/**
	 * Returns the vehicle that the state describe
	 * @return the vehicle that the state describe
	 */
	public Vehicle getVehicle();
	
	/**
	 * add the given observer to the state
	 * @param obs the observer to add to the state
	 */
	public void addObserver(VehicleStateObserver obs);
	
	/**
	 * Returns all observer on the state
	 * @return all observer on the state
	 */
	public List<VehicleStateObserver> getObservers();
	
	/**
	 * define the react method that the state will use to notify the observer when being added to a vehicle
	 */
	public void reactToAdd();
	
}
