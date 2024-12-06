package Vlille;

import java.util.List;

/**
 * RedistributionMethod interface
 * Giving a range of different methods to reallocate and add vehicle for a control center
 */
public interface RedistributionMethod {
	
	/**
	 * Redistribute the vehicles between the given stations
	 * @param l the list of stations to reallocates the vehicles
	 */
	public void redistributeVehicles(List<RentalStation> l);
	
	/**
	 * insert a vehicle between the given stations
	 * @param vehicle the vehicle to insert in the station
	 * @param l the list of station to insert the vehicle in
	 * @throws IllegalArgumentException if all RentalStation are full
	 */
	public void insertVehicle(Vehicle vehicle, List<RentalStation> l) throws IllegalArgumentException;
	
}
