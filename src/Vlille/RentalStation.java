package Vlille;

import java.util.List;
import java.util.NoSuchElementException;

import Vlille.actor.VehicleEmplacement;
import Vlille.exceptions.FullStationException;

/**
 * RentalStation class
 * Represent the stations that stores bikes
 */
public abstract class RentalStation {
	
	/**
	 * the id of the station
	 */
	protected String id;
	
	/**
	 * all the emplacements in the station
	 */
	protected VehicleEmplacement[] emplacements;
	
	/**
	 * the number of emplacements in the station
	 */
	protected int capacity;
	
	/**
	 * the current number of used emplacements
	 */
	protected int nbUsedSlots;
	
	/**
	 * all the observer on this station
	 */
	protected List<StationObserver> observers;
	
	/**
	 * constructor of RentalStations
	 * @param id the id of the station
	 * @param capacity the number of emplacements in the station
	 * @throws IllegalArgumentException if the capacity given isn't between 10 and 20 included
	 * @throws IllegalArgumentException if one of the given emplacements is null
	 * @throws IllegalArgumentException if the number of given emplacements don't match the capacity
	 * @throws IllegalArgumentException if an emplacement isn't empty
	 */
	protected RentalStation(String id, int capacity, VehicleEmplacement[] emplacements) throws IllegalArgumentException{
		//TODO
	}
	
	/**
	 * apply the effect of a period on the station and it's elements
	 */
	public void applyPeriod() {
		//TODO
	}
	
	/**
	 * add an observer to the station
	 * @param obs the observer on the station
	 */
	public void addObserver(StationObserver obs) {
		//TODO
	}
	
	/**
	 * add a vehicle to the station if the station is not full
	 * @param vehicle the vehicle to add in the station
	 * @throws FullStationException if the station has no free slots
	 */
	public void addVehicle(Vehicle vehicle) throws FullStationException {
		//TODO
	}
	
	/**
	 * Returns all the vehicle in the station
	 * @return all the vehicle in the station
	 */
	public List<Vehicle> getVehicles(){
		//TODO
		return null;
	}
	
	/**
	 * Returns the list of Vehicles available
	 * @return the list of Vehicles available
	 */
	public List<Vehicle> availableVehicles(){
		//TODO
		return null;
	}
	
	/**
	 * remove a vehicle from a station
	 * @param vehicle the vehicle to remove from the station
	 * @throws NoSuchElementException if the vehicle isn't in the station
	 */
	public void removeVehicle(Vehicle vehicle) throws NoSuchElementException{
		//TODO
	}
	
	/**
	 * remove a vehicle from a station, without noticing the control center
	 * @param vehicle the vehicle to steel from the station
	 * @throws NoSuchElementException if the vehicle isn't in the station
	 */
	public void steelVehicle(Vehicle vehicle) throws NoSuchElementException{
		//TODO
	}
	
	/**
	 * Returns the capacity of the station
	 * @return the capacity of the station
	 */
	public int getCapacity() {
		//TODO
		return 0;
	}
	
	/**
	 * Returns the number of free slots in the station
	 * @return the number of free slots in the station
	 */
	public int numberFreeSlots() {
		//TODO
		return 0;
	}
	
	/**
	 * Returns the number of used slots in the station
	 * @return the number of used slots in the station
	 */
	public int numberUsedSlots() {
		//TODO
		return 0;
	}
}
