package Vlille.rentalStation;

import Vlille.RentalStation;
import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.abstractEmplacement.ALLInOneEmplacement;

/**
 * RentalStationALLInOne class
 * Represent a station with all it's emplacements defined as ALLInOneEmplacement
 */
public class RentalStationALLInOne extends RentalStation {

	/**
	 * Constructor of RentalStationALLInOne
	 * @param id the id of the station
	 * @param capacity the capacity of the station, should be between 10 and 20 included
	 */
	public RentalStationALLInOne(String id, int capacity){
		super(id, capacity, createEmplacements(capacity));
	}
	
	/**
	 * Returns an array of ALLInOneEmplacement with the length of the given capacity
	 * @param capacity the length of the array
	 * @return an array of ALLInOneEmplacement with the length of the given capacity
	 */
	private static VehicleEmplacement[] createEmplacements(int capacity) {
		VehicleEmplacement[] emplacements = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity ; i++) {
			emplacements[i] = new ALLInOneEmplacement();
		}
		return emplacements;
	}
}
