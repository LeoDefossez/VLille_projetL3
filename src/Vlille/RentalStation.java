package Vlille;

import java.util.ArrayList;
import java.util.LinkedList;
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
	private int capacity;
	
	/**
	 * the current number of used emplacements
	 */
	private int nbUsedSlots;
	
	/**
	 * all the observer on this station
	 */
	protected List<StationObserver> observers;
	
	/**
	 * constructor of RentalStations
	 * @param id the id of the station
	 * @param capacity the number of emplacements in the station
	 * @param emplacements all the emplacements of this station
	 * @throws IllegalArgumentException if the capacity given isn't between 10 and 20 included
	 * @throws IllegalArgumentException if the number of given emplacements don't match the capacity
	 * @throws IllegalArgumentException if one of the given emplacements is null
	 * @throws IllegalArgumentException if an emplacement isn't empty
	 */
	protected RentalStation(String id, int capacity, VehicleEmplacement[] emplacements) throws IllegalArgumentException{
		if(capacity < 10 || capacity > 20) {
			throw new IllegalArgumentException("the given capacity was not between 10 or 20 included");
		}
		if(emplacements.length != capacity) {
			throw new IllegalArgumentException("the number of emplacements didn't match the given capacity");
		}
		for(int i = 0; i < capacity; i++) {
			if(emplacements[i] == null) {
				throw new IllegalArgumentException("One of the given emplacements is null");
			}
			if(emplacements[i].isUsed()) {
				throw new IllegalArgumentException("One of the given emplacements is not empty");
			}
		}
		this.id = id;
		this.capacity = capacity;
		this.emplacements = emplacements;
		this.nbUsedSlots = 0;
		this.observers = new LinkedList<StationObserver>();
	}
	
	/**
	 * Returns the id of the station
	 * @return the id of the station
	 */
	public String getId() {
		return this.id;
	}
	
	/**
	 * apply the effect of a period on the station and it's elements
	 */
	public void applyPeriod() {
		for(int i = 0; i < capacity; i++) {
			this.emplacements[i].actOnVehicle();
		}
	}
	
	/**
	 * add an observer to the station
	 * @param obs the observer on the station
	 */
	public void addObserver(StationObserver obs) {
		this.observers.add(obs);
	}
	
	/**
	 * Returns all observers on the station
	 * @return all observers on the station
	 */
	public List<StationObserver> getObservers() {
		return this.observers;
	}
	
	/**
	 * return a rented vehicle to the station if the station is not full
	 * @param vehicle the vehicle to return to the station
	 * @throws FullStationException if the station has no free slots
	 */
	public void returnVehicle(Vehicle vehicle) throws FullStationException {
		this.addVehicle(vehicle);
		for(StationObserver obs : this.observers) {
			obs.reactToReturnVehicleStation(this, vehicle);
		}
	}
	
	/**
	 * add a vehicle to the station if the station is not full
	 * @param vehicle the vehicle to add to the station
	 * @throws FullStationException if the station has no free slots
	 */
	public void addVehicle(Vehicle vehicle) throws FullStationException {
		Boolean done = false;
		int i =0;
		if(this.nbUsedSlots == this.capacity) {
			throw new FullStationException("Can't add a vehicle in a station already full");
		}
		while(!done && i < this.capacity) {
			if(! this.emplacements[i].isUsed()) {
				this.emplacements[i].setVehicle(vehicle);
				done = true;
				this.nbUsedSlots++;
			}
			i++;
		}
	}
	
	/**
	 * Returns all the vehicle in the station
	 * @return all the vehicle in the station
	 */
	public List<Vehicle> getVehicles(){
		List<Vehicle> res = new ArrayList<Vehicle>();
		for(int i = 0; i < capacity; i++) {
			if(this.emplacements[i].isUsed()) {
				res.add(this.emplacements[i].getVehicle());
			}
		}
		return res;
	}
	
	/**
	 * Returns the list of Vehicles available
	 * @return the list of Vehicles available
	 */
	public List<Vehicle> availableVehicles(){
		List<Vehicle> res = new ArrayList<Vehicle>();
		for(int i = 0; i < capacity; i++) {
			if(this.emplacements[i].isUsed() && this.emplacements[i].getVehicle().isUsable()) {
				res.add(this.emplacements[i].getVehicle());
			}
		}
		return res;
	}
	
	/**
	 * rent a vehicle from a station
	 * @param vehicle the vehicle to rent from the station
	 * @throws NoSuchElementException if the vehicle isn't in the station
	 */
	public void rentVehicle(Vehicle vehicle) throws NoSuchElementException{
		this.removeVehicle(vehicle);
		for(StationObserver obs : this.observers) {
			obs.reactToRentVehicleStation(this, vehicle);
		}
	}
	
	/**
	 * remove a vehicle from a station, without noticing the control center
	 * @param vehicle the vehicle to remove from the station
	 * @throws NoSuchElementException if the vehicle isn't in the station
	 */
	public void removeVehicle(Vehicle vehicle) throws NoSuchElementException{
		Boolean done = false;
		int i =0;
		while(!done && i < this.capacity) {
			if (this.emplacements[i].getVehicle() == vehicle) {
				this.emplacements[i].removeVehicle();
				done = true;
				this.nbUsedSlots--;
			}
			i++;
		}
		if(!done) {
			throw new NoSuchElementException("the given vehicle is not in the station");
		}
	}
	
	/**
	 * Returns the capacity of the station
	 * @return the capacity of the station
	 */
	public int getCapacity() {
		return this.capacity;
	}
	
	/**
	 * Returns the number of free slots in the station
	 * @return the number of free slots in the station
	 */
	public int numberFreeSlots() {
		return this.capacity - this.nbUsedSlots;
	}
	
	/**
	 * Returns the number of used slots in the station
	 * @return the number of used slots in the station
	 */
	public int numberUsedSlots() {
		return this.nbUsedSlots;
	}
}
