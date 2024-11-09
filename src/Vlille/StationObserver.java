package Vlille;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in Station
 */
public interface StationObserver {
	
	/**
	 * Define how the observer react when a vehicle is added in the station
	 * @param station the station that used the addVehicle method
	 * @param vehicle the vehicle that has been added to the station
	 */
	public void ReactToAddVehicleStation(RentalStation station, Vehicle vehicle);
	
	/**
	 * Define how the observer react when a vehicle is removed from the station
	 * @param station the station that used the addVehicle method
	 * @param vehicle the vehicle that has been added to the station
	 */
	public void ReactToRemoveVehicleStation(RentalStation station, Vehicle vehicle);
}
