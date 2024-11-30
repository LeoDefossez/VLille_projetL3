package Vlille;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;

import Vlille.exceptions.FullCenterException;
import Vlille.vehicleState.basicVehicleState.StolenVehicleState;

/**
 * ControlCenter class
 * Giving the common behavior between all ControlCenter
 */
public abstract class ControlCenter implements StationObserver, VehicleStateObserver {
	
	/**
	 * the maximum of period a a station can be empty
	 */
	public int MAX_EMPTY_DURATION = 2;
	
	/**
	 * the maximum of period a a station can be full
	 */
	public int MAX_FULL_DURATION = 2;
	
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
	protected ControlCenter(ReallocationMethod reacMethod) {
		this.vehicles = new ArrayList<>();
		this.stations = new ArrayList<>();
		this.reacMethod = reacMethod;
		this.currentCapacity = 0;
		this.currentUsedCapacity = 0;
		this.rentedVehicles = new HashMap<>();
		this.emptyStationsDuration = new HashMap<>();
		this.fullStationsDuration = new HashMap<>();
	}
	
	/**
	 * set a new ReallocationMethod to the center
	 * @param reacMethod the new ReallocationMethod
	 */
	public void setReallocationMethod(ReallocationMethod reacMethod) {
		this.reacMethod = reacMethod;
	}
	
	/**
	 * Returns the current ReallocationMethod of the center
	 * @return the current ReallocationMethod of the center
	 */
	public ReallocationMethod getReallocationMethod() {
		return this.reacMethod;
	}
	
	
	/**
	 * add a vehicle to the ControlCenter
	 * @param vehicle the vehicle to add to the ControlCenter
	 * @throws FullCenterException if the number of vehicle is equals to the capacity of all stations
	 */
	public void addVehicle(Vehicle vehicle) throws FullCenterException{
		if(this.currentCapacity == this.currentUsedCapacity ) {
			throw new FullCenterException("the center can't manage more vehicle, not enough stations");
		}
		this.vehicles.add(vehicle);
		this.reacMethod.insertVehicle(vehicle, stations);
		this.currentUsedCapacity++;
		vehicle.getVehicleState().addObserver(this);
	}
	
	/**
	 * remove a vehicle from the ControlCenter
	 * even if the vehicle is currently rented, this method can remove it from the managed vehicles
	 * @param vehicle the vehicle to remove from the ControlCenter
	 * @throws NoSuchElementException if the vehicle isn't managed by the control center
	 */
	public void removeVehicle(Vehicle vehicle) throws NoSuchElementException {
		boolean done = false;
		if(! this.containVehicle(vehicle)) {
			throw new NoSuchElementException("the given vehicle isn't managed by the station");
		}
		if(this.rentedVehicles.containsKey(vehicle)) {
			this.rentedVehicles.remove(vehicle);
		}
		else {
			int i = 0;
			//it's possible that the vehicle is not in a station if it has been stolen
			while(!done && i < this.stations.size()) {
				if(this.stations.get(i).getVehicles().contains(vehicle)) {
					this.stations.get(i).removeVehicle(vehicle);
					done = true;
				}
				i++;
			}
		}
		List<Vehicle> temp = new ArrayList<>(this.vehicles);
		for (Vehicle v : temp) {
			if(v.equals(vehicle)) {
				this.vehicles.remove(v);
			}
		}
		this.currentUsedCapacity--;
	}
	
	/**
	 * tell if the given vehicle is managed by the station
	 * @param vehicle the vehicle supposed to be managed by the station
	 * @return true iff the vehicle is managed by the station
	 */
	public boolean containVehicle(Vehicle vehicle) {
		boolean b = false;
		for (Vehicle v : this.vehicles) {
			b = b || v.equals(vehicle);
		}
		return b;
	}
	
	
	/**
	 * Returns all the vehicles managed by the control center
	 * @return all the vehicles managed by the control center
	 */
	public List<Vehicle> getVehicles(){
		return this.vehicles;
	}
	
	/**
	 * Returns the maximum number of vehicle the control center can manage
	 * @return the maximum number of vehicle the control center can manage
	 */
	public int getMaxVehicleCapacity() {
		return this.currentCapacity;
	}
	
	/**
	 * Returns the left number of vehicle the control center can manage
	 * @return the left number of vehicle the control center can manage
	 */
	public int getLeftVehicleCapacity() {
		return this.currentUsedCapacity;
	}
	
	/**
	 * add a new station to the ControlCenter
	 * that station should be empty for the control center to accept it
	 * @param station the vehicle to add to the ControlCenter
	 * @throws IllegalArgumentException if the station is not empty
	 */
	public void addStation(RentalStation station) throws IllegalArgumentException{
		if(station.numberUsedSlots() != 0) {
			throw new IllegalArgumentException("the given station already have vehicle in it, the control center can't manage it");
		}
		this.stations.add(station);
		this.currentCapacity += station.getCapacity();
		station.addObserver(this);
	}
	
	/**
	 * remove a station from the ControlCenter
	 * but keep the vehicle that where in the station and redistribute them
	 * @param station the station to remove from the ControlCenter
	 * @throws NoSuchElementException if the station isn't managed by the control center
	 * @throws IllegalStateException if by removing the station the control center won't be able to manage all the vehicle currently being managed
	 */
	public void removeStation(RentalStation station) throws NoSuchElementException, IllegalStateException {
		if(! this.stations.contains(station)) {
			throw new NoSuchElementException("the given station ins't managed by the control center");
		}
		if(this.currentUsedCapacity - station.getCapacity() < 0) {
			throw new IllegalStateException("can't remove the station, the control center would'nt have enough capacity");
		}
		//getting the vehicle in the station
		List<Vehicle> temp_vehicles = station.getVehicles();
		
		this.stations.remove(station);
		this.currentCapacity -= station.getCapacity();
		
		// Redistribution of the left vehicles
		for(Vehicle v : temp_vehicles) {
			this.reacMethod.insertVehicle(v, this.stations);
		}
	
	}
	
	/**
	 * Returns all the stations managed by the control center
	 * @return all the stations managed by the control center
	 */
	public List<RentalStation> getStations(){
		return this.stations;
	}
	
	/**
	 * Returns a map with the rented vehicle and the time they have been rented
	 * @return a map with the rented vehicle and the time they have been rented
	 */
	public Map<Vehicle,Integer> getRentedVehiclesDuration(){
		return this.rentedVehicles;
	}
	
	/**
	 * Returns a map with the empty station and the time they have been empty
	 * @return a map with the empty station and the time they have been empty
	 */
	public Map<RentalStation,Integer> getEmptyStationsDuration(){
		return this.emptyStationsDuration;
	}
	
	/**
	 * Returns a map with the full station and the time they have been full
	 * @return a map with the full station and the time they have been full
	 */
	public Map<RentalStation,Integer> getFullStationsDuration(){
		return this.fullStationsDuration;
	}
	
	@Override
	public void reactToReturnVehicleStation(RentalStation station, Vehicle vehicle) throws NoSuchElementException{
		if(! this.stations.contains(station)) {
			throw new NoSuchElementException("the given station isn't managed by the control center");
		}
		if(! this.vehicles.contains(vehicle)) {
			throw new NoSuchElementException("the given vehicle isn't managed by the control center");
		}
		int period = this.rentedVehicles.get(vehicle);
		this.rentedVehicles.remove(vehicle);
		vehicle.use(period);
	}

	@Override
	public void reactToRentVehicleStation(RentalStation station, Vehicle vehicle) throws NoSuchElementException {
		if(! this.stations.contains(station)) {
			throw new NoSuchElementException("the given station isn't managed by the control center");
		}
		if(! this.vehicles.contains(vehicle)) {
			throw new NoSuchElementException("the given vehicle isn't managed by the control center");
		}
		
		this.rentedVehicles.put(vehicle, 0);
		
	}
	
	/**
	 * apply the effect of a period on the control center and it's elements
	 */
	public void applyPeriod() {
		// incrementation of all rent periods
		for(Entry<Vehicle, Integer> entry : this.rentedVehicles.entrySet()) {
			entry.setValue(entry.getValue() + 1);
		}
		
		// using the verify methods
		this.verifyFullStations();
		this.verifyEmptyStations();
		this.verifyVehiclesInStations();
		
		// using the applyPeriod method for all stations
		for(RentalStation s : this.stations) {
			s.applyPeriod();
		}
		
		// applying the effect of the workers
		this.applyWorkerEffects();
	}
	
	/**
	 * verify if all the vehicles are either rented or in the stations.
	 * Either way, the control center consider it as stolen, and stop managing it
	 */
	protected void verifyVehiclesInStations() {
		List<Vehicle> currentVehicles = new ArrayList<>();
		List<Vehicle> copy = new ArrayList<>(this.vehicles);
		//making sure to not take into account the rented vehicles
		for(Vehicle v : this.rentedVehicles.keySet()) {
			copy.remove(v);
		}
		
		for(RentalStation s : this.stations) {
			currentVehicles.addAll(s.getVehicles());
		}
		
		// 
		if(!(currentVehicles.size() == copy.size())) {
			for(Vehicle v : copy) {
				if(! currentVehicles.contains(v)) {
					v.getVehicleState().addState(new StolenVehicleState(v));;
				}
			}
		}
	}
	
	/**
	 * verify all stations to know which of them are full
	 * if a station has been full for too long, reallocate all vehicles
	 * reseting the counters after reallocating
	 */
	protected void verifyFullStations() {
		boolean stop = false;
		int count;
		Map<RentalStation,Integer> temp = this.fullStationsDuration;
		this.fullStationsDuration = new HashMap<>();
		java.util.Iterator<RentalStation> it = this.stations.iterator();
		
		while( it.hasNext() && !stop) {
			RentalStation s = it.next();
			if(s.numberFreeSlots() == 0) {
				if(temp.containsKey(s)) {
					count = temp.get(s);
					this.fullStationsDuration.put(s, count + 1);
				}
				else {
					this.fullStationsDuration.put(s, 1);
				}
				stop = this.fullStationsDuration.get(s) > this.MAX_FULL_DURATION;
			}
		}
		
		if(stop) {
			this.reacMethod.reallocateVehicles(this.stations);
			this.emptyStationsDuration = new HashMap<>();
			this.fullStationsDuration = new HashMap<>();
		}
	}
	
	/**
	 * verify all stations to know which of them are empty 
	 * if a station has been empty for too long, reallocate all vehicles
	 * reseting the counters after reallocating
	 */
	protected void verifyEmptyStations() {
		boolean stop = false;
		int count;
		Map<RentalStation,Integer> temp = this.emptyStationsDuration;
		this.emptyStationsDuration = new HashMap<>();
		java.util.Iterator<RentalStation> it = this.stations.iterator();
		
		while( it.hasNext() && !stop) {
			RentalStation s = it.next();
			if(s.numberUsedSlots() == 0) {
				if(temp.containsKey(s)) {
					count = temp.get(s);
					this.emptyStationsDuration.put(s, count + 1);
				}
				else {
					this.emptyStationsDuration.put(s, 1);
				}
				stop = this.emptyStationsDuration.get(s) > this.MAX_EMPTY_DURATION;
			}
		}
		
		if(stop) {
			this.reacMethod.reallocateVehicles(this.stations);
			this.emptyStationsDuration = new HashMap<>();
			this.fullStationsDuration = new HashMap<>();
		}
	}
	
	/**
	 * apply the effect of the workers managed by the station
	 */
	protected abstract void applyWorkerEffects();

}
