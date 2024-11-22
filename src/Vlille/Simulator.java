package Vlille;

import java.util.Map;

import Vlille.util.MutableTuple;

/**
 * The simulator that apply all external effects on a Control Center
 * And display all useful information that append on the Control Center
 */
public class Simulator {
	
	/**
	 * The time interval at which a vehicle will be stolen 
	 * if left alone in a station.
	 */
	public static final int INTERVAL_FOR_ROBBING = 2;
	
	/**
	 * the control center that the simulation apply to
	 */
	private ControlCenter center;
	
	/**
	 * the displayer used to display informations
	 */
	private Displayer displayer;
	
	/**
	 * the number of periods the simulation as executed
	 */
	private int nbPeriodSimultated;
	
	/**
	 * the map representing the station with a single vehicle in
	 * associated to a tuple with the vehicle that is in the station, and the time it has been alone
	 */
	private Map<RentalStation, MutableTuple<Vehicle,Integer>> stationWithOneVehicle;
	
	/**
	 * a map representing the vehicle currently in use, and the remaining usage time
	 */
	private Map<Vehicle, Integer> vehiclesInUse;
	
	
	/**
	 * constructor of simulator that applying external effects on a Control Center
	 * @param center the control Center that the simulator will apply on
	 * @param displayer the displayer used to display useful information
	 */
	public Simulator(ControlCenter center, Displayer displayer) {
		//TODO
	}
	
	/**
	 * Returns the control center that the simulator apply on
	 * @return the control center that the simulator apply on
	 */
	public ControlCenter getControlCenter() {
		//TODO
		return null;
	}
	
	/**
	 * simulate a entire period of the simulation
	 */
	public void simulateOnePeriod() {
		//TODO
	}
	
	/**
	 * simulate a given number of period
	 * @param nbPeriod the number of period to simulate
	 */
	public void simulatePeriods(int nbPeriod) {
		//TODO
	}
	
	/**
	 * verify in all the station of the control center
	 * which one of them only have one vehicle, and remember it
	 * if a same vehicle is left alone for too long, the simulation steal it
	 */
	private void verifyStationWithOneVehicle() {
		//TODO
	}
	
	/**
	 * decrements the left number of period of use for all currently rented vehicle
	 */
	private void decrementTimeForVehicleUses() {
		//TODO
	}
	
	/**
	 * return all vehicle that has no time of use left
	 * return them to random stations of the control center
	 */
	private void returnSomeVehicles() {
		//TODO
	}
	
	/**
	 * rent a random number of vehicle in the control center, 
	 * during a random number of periods
	 */
	private void rentSomeVehicles() {
		//TODO
	}
	
	
}
