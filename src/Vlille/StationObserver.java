package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in Station
 */
public interface StationObserver {
	
	/**
	 * Define how the observer react when a vehicle is added in the station
	 */
	public void ReactToAddVehicleStation();
	
	/**
	 * Define how the observer react when a vehicle is removed from the station
	 */
	public void ReactToRemoveVehicleStation();
}
