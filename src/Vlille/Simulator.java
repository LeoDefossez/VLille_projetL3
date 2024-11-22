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
	
	
	///TODO 
	// ecrire les autre methodes
}
