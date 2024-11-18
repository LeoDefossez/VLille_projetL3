package Vlille;

import java.util.NoSuchElementException;

/**
 * VehicleStateObserver class
 * Giving a range of method to react to change in Station
 */
public interface StationObserver {
	
	/**
	 * Define how the observer react when a vehicle is returned in the station
	 * @param station the station that used the addVehicle method
	 * @param vehicle the vehicle that has been added to the station
	 * @throws NoSuchElementException if the vehicle is not managed by the observer
	 * @throws NoSuchElementException if the station is not managed by the observer
	 */
	public void reactToReturnVehicleStation(RentalStation station, Vehicle vehicle) throws NoSuchElementException;
	
	/**
	 * Define how the observer react when a vehicle is rented from the station
	 * @param station the station that used the addVehicle method
	 * @param vehicle the vehicle that has been added to the station
	 * @throws NoSuchElementException if the vehicle is not managed by the observer
	 * @throws NoSuchElementException if the station is not managed by the observer
	 */
	public void reactToRentVehicleStation(RentalStation station, Vehicle vehicle);
}
