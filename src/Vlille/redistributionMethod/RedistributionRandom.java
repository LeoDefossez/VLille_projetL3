package Vlille.redistributionMethod;

import java.util.ArrayList;
import java.util.List;

import Vlille.RedistributionMethod;
import Vlille.RentalStation;
import Vlille.Vehicle;
import java.util.Random;

/**
 * RedistributionRandom class
 * implements the reallocation method using a randomized approach
 */
public class RedistributionRandom implements RedistributionMethod {
	
	/**
	 * Constructor of RedistributionRandom
	 * A reallocation method using a randomized approach
	 */
	public RedistributionRandom() {
		//Nothing
	}
	
	@Override
	public void redistributeVehicles(List<RentalStation> l) {
		List<Vehicle> temp;
		List<Vehicle> vehicles = new ArrayList<>();
		//making a copy to make sure the suppression of stations don't impact the control center
		List<RentalStation> copy = new ArrayList<>(l);
		for(RentalStation s : copy) {
			temp = s.getVehicles();
			for(Vehicle v : temp) {
				vehicles.add(v);
				s.removeVehicle(v);
			}
		}
		for(Vehicle v : vehicles) {
			copy =  insertVehicleAux(v,  copy);
		}
	}
	
	/**
	 * insert a vehicle between the given stations
	 * @param vehicle the vehicle to insert in the station
	 * @param l the list of station to insert the vehicle in
	 * @return the List of rentalStation not known to be full yet
	 * @throws IllegalArgumentException if all RentalStation are full
	 */
	private List<RentalStation> insertVehicleAux(Vehicle vehicle, List<RentalStation> l) throws IllegalArgumentException{
		Random random = new Random();
		boolean done = false;
		while(!done && l.size() >0) {
			int randomInt = random.nextInt(l.size());
			if(l.get(randomInt).numberFreeSlots() == 0) {
				l.remove(randomInt);
			}
			else {
				l.get(randomInt).addVehicle(vehicle);
				done = true;
			}
		}
        if(!done) {
        	throw new IllegalArgumentException("None of the given stations has an empty emplacement");
        }
		return l;
	}
	
	@Override
	public void insertVehicle(Vehicle vehicle, List<RentalStation> l) {
		this.insertVehicleAux(vehicle, new ArrayList<>(l));
	}

}
