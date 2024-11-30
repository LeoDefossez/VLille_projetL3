package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in vehicleStates
 */
public interface VehicleStateObserver {
	
	/**
	 * Define how the observer react when a state of a vehicle add a discharged state
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToAddDischargedState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when a state of a vehicle add a broken state
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToAddBrokenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when a state of a vehicle add a stolen state
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToAddStolenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when a state of a vehicle add a maintenance state
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToAddMaintenanceState(Vehicle vehicle);
	
}
