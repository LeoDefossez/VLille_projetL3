package Vlille;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;

import Vlille.util.MutableTuple;

/**
 * The simulator that apply all external effects on a Control Center
 * And display all useful information that append on the Control Center
 */
public class Simulator implements StationObserver, VehicleStateObserver {
	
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
		this.center = center;
		this.displayer = displayer;
		this.nbPeriodSimultated = 0;
		this.stationWithOneVehicle = new HashMap<>();
		this.vehiclesInUse = new HashMap<>();
		for (Vehicle v : center.getVehicles()) {
			v.getVehicleState().addObserver(this);
		}
		for(RentalStation s : center.getStations()) {
			s.addObserver(this);
		}
	}
	
	/**
	 * Returns the control center that the simulator apply on
	 * @return the control center that the simulator apply on
	 */
	public ControlCenter getControlCenter() {
		return this.center;
	}
	
	/**
	 * Returns all vehicle that are currently known to be alone in the stations, and the duration
	 * Does not uses the verify method, hence the vehicle returned are the last known vehicle to be alone since the last verification
	 * @return all vehicle that are currently known to be alone in the stations, and the duration
	 */
	public List<MutableTuple<Vehicle,Integer>> getAloneVehicles(){
		List<MutableTuple<Vehicle,Integer>> res = new ArrayList<>();
		for (RentalStation s : this.stationWithOneVehicle.keySet()) {
			res.add(this.stationWithOneVehicle.get(s));
		}
		return res;
	}
	
	
	/**
	 * simulate a entire period of the simulation
	 */
	public void simulateOnePeriod() {
		this.nbPeriodSimultated++;

		this.verifyStationWithOneVehicle();
		this.decrementTimeForVehicleUses();
		this.returnSomeVehicles();
		this.rentSomeVehicles();
		this.center.applyPeriod();
		
		this.displayer.display("-".repeat(20));
		this.displayer.display("number of period simulated on this center : " + this.nbPeriodSimultated);
		this.displayer.display("the center currently manage " + this.center.getVehicles().size() +
				" vehicles, for a total capacity of " + this.center.getMaxVehicleCapacity());
		this.displayer.display("current number of rented vehicles : " + this.vehiclesInUse.size());
		for(RentalStation s : this.center.getStations()) {
			this.displayer.display("the station " + s.getId() + " currently has " +
					s.numberUsedSlots() + " vehicles, for a capacity of " + s.getCapacity() +
					", " + s.availableVehicles().size() + " of them are usables");
		}
		this.displayer.display("-".repeat(20));
		
	}
	
	/**
	 * simulate a given number of period
	 * @param nbPeriod the number of period to simulate
	 */
	public void simulatePeriods(int nbPeriod) {
		for (int i = 0; i < nbPeriod; i++) {
			simulateOnePeriod();
		}
	}
	
	/**
	 * verify in all the station of the control center
	 * which one of them only have one vehicle, and remember it
	 * if a same vehicle is left alone for too long, the simulation steal it
	 */
	public void verifyStationWithOneVehicle() {
		Map<RentalStation, MutableTuple<Vehicle,Integer>> temp = this.stationWithOneVehicle;
		this.stationWithOneVehicle = new HashMap<>();
		List<RentalStation> stations = this.center.getStations();
		for (RentalStation s : stations) {
			//verify the station has only one vehicle
			if(s.numberUsedSlots() == 1) {
				Vehicle v = s.getVehicles().get(0);
				//verify if the vehicle is the same as the one from the last period
				if(temp.containsKey(s) && temp.get(s).getFirst().equals(v)) {
					// if the vehicle can be robbed, robbing it
					if(temp.get(s).getSecond() == INTERVAL_FOR_ROBBING - 1 ) {
						s.removeVehicle(v);
					}
					//else incrementing the time known to the vehicle being alone
					else {
						MutableTuple<Vehicle,Integer> t = temp.get(s);
						t.setSecond(t.getSecond()+1);
						this.stationWithOneVehicle.put(s, t);
					}
				//else remember the new association
				}
				else {
					this.stationWithOneVehicle.put(s, new MutableTuple<>(v,1));
				}
			}
		}
	}
	
	/**
	 * decrements the left number of period of use for all currently rented vehicle
	 */
	private void decrementTimeForVehicleUses() {
		for (Vehicle v : this.vehiclesInUse.keySet()) {
			this.vehiclesInUse.put(v, this.vehiclesInUse.get(v) - 1);
		}
	}
	
	/**
	 * return all vehicle that has no time of use left
	 * return them to random stations of the control center
	 */
	private void returnSomeVehicles() {
		Random random = new Random();
		List<RentalStation> l = new ArrayList<>(this.center.getStations());
		int randomInt;
		Set<Vehicle> vehicles = new HashSet<Vehicle>(this.vehiclesInUse.keySet());
		for (Vehicle v : vehicles) {
			//if the vehicle should be returned, remove it from the vehicle in use, and return it to a random station
			if(this.vehiclesInUse.get(v) == 0) {
				this.vehiclesInUse.remove(v);
				//finding a station to add the vehicle to
				randomInt = random.nextInt(l.size());
				while(l.get(randomInt).numberFreeSlots() == 0) {
					l.remove(randomInt);
					randomInt = random.nextInt(l.size());
				}
				//add the vehicle to the first station with enough free slots found
				l.get(randomInt).returnVehicle(v);
			}
		}
	}
	
	/**
	 * rent a random number of vehicle in the control center, 
	 * during a random number of periods
	 */
	private void rentSomeVehicles() {
		Random random = new Random();
		int randomInt;
		int randomInt2;
		int randomInt3;
		int randomInt4;
		List<Vehicle> vehicles = new ArrayList<>(this.center.getVehicles());
		List<RentalStation> stations = new ArrayList<>(this.center.getStations());
		// to not rent all vehicle at the same time we rent at much,
		// 1/4 of all the vehicles (+1, so that if there is only 1 we can still rent it)
		randomInt = random.nextInt(vehicles.size()/4 + 1);
		
		for (int i = 0; i < randomInt && stations.size() != 0; i++) {
			randomInt2 = random.nextInt(stations.size());
			//making sure the station has a some availaibles vehicles
			while(stations.get(randomInt2).availableVehicles().size() == 0 && stations.size() > 1) {
				stations.remove(randomInt2);
				randomInt2 = random.nextInt(stations.size());
			}
			//if the while has stopped, and the station is empty, then there is no availables vehicle
			//so we stop the search
			if(stations.get(randomInt2).availableVehicles().size() == 0) {
				break;
			}
			
			//getting a random Vehicle
			RentalStation s = stations.get(randomInt2);
			
			randomInt3 = random.nextInt(s.availableVehicles().size());
			Vehicle v = s.availableVehicles().get(randomInt3);
			s.rentVehicle(v);
			
			//deciding how much time to rent the vehicle
			//we put it between 1 and 5
			randomInt4 = random.nextInt(5) + 1;
			this.vehiclesInUse.put(v, randomInt4);
		}
	}

	@Override
	public void reactToReturnVehicleStation(RentalStation station, Vehicle vehicle) throws NoSuchElementException {
		this.displayer.display("the vehicle : " + vehicle.vehicleSpecificity() + " has return to the station : " + station.getId());
		
	}

	@Override
	public void reactToRentVehicleStation(RentalStation station, Vehicle vehicle) {
		this.displayer.display("the vehicle : " + vehicle.vehicleSpecificity() + " has been rented from the station : " + station.getId());
	}

	@Override
	public void reactToAddDischargedState(Vehicle vehicle) {
		this.displayer.display("the vehicle : " + vehicle.vehicleSpecificity() + " has entered a discharged state" );
	}

	@Override
	public void reactToAddBrokenState(Vehicle vehicle) {
		this.displayer.display("the vehicle : " + vehicle.vehicleSpecificity() + " has entered a broken state" );
	}

	@Override
	public void reactToAddStolenState(Vehicle vehicle) {
		this.displayer.display("the vehicle : " + vehicle.vehicleSpecificity() + " has entered a stolen state" );
	}

	@Override
	public void reactToAddMaintenanceState(Vehicle vehicle) {
		// Nothing
	}
	
	
}
