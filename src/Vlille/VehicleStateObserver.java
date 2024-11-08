package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in vehicleStates
 */
public interface VehicleStateObserver {
	
	/**
	 * Define how the observer react when the state of a vehicle is set to NormalState
	 */
	public void reactToNormalState();
	
	/**
	 * Define how the observer react when the state of a vehicle is set to DischargedState
	 */
	public void reactToDischargedState();
	
	/**
	 * Define how the observer react when the state of a vehicle is set to BrokenState
	 */
	public void reactToBrokenState();
	
	/**
	 * Define how the observer react when the state of a vehicle is set to StolenState
	 */
	public void reactToStolenState();
	
	/**
	 * Define how the observer react when the state of a vehicle is set to MaintenanceState
	 */
	public void reactToMaintenanceState();
	
}
