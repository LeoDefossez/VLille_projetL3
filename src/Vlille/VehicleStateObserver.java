package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in vehicleStates
 */
public interface VehicleStateObserver {
	
	/**
	 * Define how the observer react when the state of a vehicle is set to NormalState
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToNormalState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to DischargedState
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToDischargedState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to BrokenState
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToBrokenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to StolenState
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToStolenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to MaintenanceState
	 * @param vehicle the vehicle that has changed state
	 */
	public void reactToMaintenanceState(Vehicle vehicle);
	
}
