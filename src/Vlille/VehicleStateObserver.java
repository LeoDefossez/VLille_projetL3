package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in vehicleStates
 */
public interface VehicleStateObserver {
	
	/**
	 * Define how the observer react when the state of a vehicle is set to NormalState
	 */
	public void reactToNormalState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to DischargedState
	 */
	public void reactToDischargedState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to BrokenState
	 */
	public void reactToBrokenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to StolenState
	 */
	public void reactToStolenState(Vehicle vehicle);
	
	/**
	 * Define how the observer react when the state of a vehicle is set to MaintenanceState
	 */
	public void reactToMaintenanceState(Vehicle vehicle);
	
}
