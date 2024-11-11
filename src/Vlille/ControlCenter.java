package Vlille;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import Vlille.exceptions.FullCenterException;

/**
 * ControlCenter class
 * Giving the common behavior between all ControlCenter
 */
public abstract class ControlCenter implements StationObserver, VehicleStateObserver {
	
	/**
	 * the maximum of period a a station can be empty
	 */
	protected int MAX_EMPTY_DURATION = 3;
	
	/**
	 * the maximum of period a a station can be full
	 */
	protected int MAX_FULL_DURATION = 3;
	
	/**
	 * all the vehicles the control center manage
	 */
	protected List<Vehicle> vehicles;
	
	/**
	 * all the stations the control center manage
	 */
	protected List<RentalStation> stations;
	
	/**
	 * the method used to reallocate vehicles in between stations
	 */
	protected ReallocationMethod reacMethod;
	
	/**
	 * the number max of vehicle the control center can manage
	 */
	protected int currentCapacity;
	
	/**
	 * the current number of vehicle the control center is managing
	 */
	protected int currentUsedCapacity;
	
	/**
	 * all the vehicles actually rented, and the number of periods they've been rented
	 */
	protected Map<Vehicle,Integer> rentedVehicles;
	
	/**
	 * all currently empty stations and the number of period since they are
	 */
	protected Map<RentalStation,Integer> emptyStationsDuration;
	
	/**
	 * all currently full stations and the number of period since they are
	 */
	protected Map<RentalStation,Integer> fullStationsDuration;
	
	/**
	 * constructor of ControlCenter
	 * @param reacMethod the method used to reallocate vehicles in between stations
	 */
	public ControlCenter(ReallocationMethod reacMethod) {
		//TODO
	}
	
	
	/**
	 * add a vehicle to the ControlCenter
	 * @param vehicle the vehicle to add to the ControlCenter
	 * @throws FullCenterException if the number of vehicle is equals to the capacity of all stations
	 */
	public void addVehicle(Vehicle vehicle) throws FullCenterException{
		//TODO
	}
	
	/**
	 * remove a vehicle from the ControlCenter
	 * even if the vehicle is currently rented, this method can remove it from the managed vehicles
	 * @param vehicle the vehicle to remove from the ControlCenter
	 * @throws NoSuchElementException if the vehicle isn't managed by the control center
	 */
	public void removeVehicle(Vehicle vehicle) throws NoSuchElementException {
		//TODO
	}
	
	/**
	 * Returns all the vehicles managed by the control center
	 * @return all the vehicles managed by the control center
	 */
	public List<Vehicle> getVehicles(){
		//TODO
		return null;
	}
	
	
	public int getMaxVehicleCapacity() {
		//TODO
		return 0;
	}
	
	public int getLeftVehicleCapacity() {
		//TODO
		return 0;
	}
	
	/**
	 * add a new station to the ControlCenter
	 * that station should be empty for the control center to accept it
	 * @param station the vehicle to add to the ControlCenter
	 * @throws IllegalArgumentException if the station is not empty
	 */
	public void addStation(RentalStation station) throws IllegalArgumentException{
		//TODO
	}
	
	/**
	 * remove a station from the ControlCenter
	 * but keep the vehicle that where in the station and redistribute them
	 * @param station the station to remove from the ControlCenter
	 * @throws NoSuchElementException if the station isn't managed by the control center
	 * @throws IllegalStateException if by removing the station the control center won't be able to manage all the vehicle currently being managed
	 */
	public void removeStation(RentalStation station) throws NoSuchElementException, IllegalStateException {
		//TODO
		// si la station peut être enlever mais possède des vehicules ils faut les redistribuer aux autres stations
	}
	
	/**
	 * Returns all the stations managed by the control center
	 * @return all the stations managed by the control center
	 */
	public List<RentalStation> getStations(){
		//TODO
		return null;
	}
	
	/**
	 * Returns the number of period the vehicle has been rented
	 * @param vehicle the vehicle supposed to be rented
	 * @return the number of period the vehicle has been rented
	 * @throws NoSuchElementException if the vehicle is not managed by the station
	 * @throws IllegalArgumentException if the vehicle is not not actually rented
	 */
	public int getRentingDuration(Vehicle vehicle) throws NoSuchElementException, IllegalArgumentException{
		//TODO
		return 0;
	}
	
	/**
	 * apply the effect of a period on the control center and it's elements
	 */
	public void applyPeriod() {
		//TODO
	}
	
	/**
	 * verify if all the vehicles are either rented or in the stations.
	 * Either way, the control center consider it as stolen, and stop managing it
	 */
	protected void verifyVehiclesInStations() {
		//TODO
	}
	
	/**
	 * verify all stations to know which of them are empty or full
	 * if a station has been empty or full for too long, reallocate all vehicles
	 * reseting the counters after reallocating
	 */
	protected void verifyFullOrEmptyStations() {
		//TODO
	}
	
	/**
	 * apply the effect of the workers managed by the station
	 */
	protected abstract void applyWorkerEffects();
	
	@Override
	public void reactToReturnVehicleStation(RentalStation station, Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToRentVehicleStation(RentalStation station, Vehicle vehicle) {
		// TODO Auto-generated method stub
	}

}
