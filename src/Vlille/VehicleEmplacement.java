package Vlille;

import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * VehicleEmplacement interface
 * Giving a range of different methods applicable on all VehicleEmplacements
 */
public interface VehicleEmplacement {
	
	/**
	 * apply the action of the emplacement on the ElectricalBike
	 * @param v the vehicle to act on 
	 * @return the remaining number of period the emplacement can act on the vehicle
	 */
	public int actOnVehicle(Vehicle v);
	
	/**
	 * apply the action of the emplacement on the ElectricalBike
	 * @param v the vehicle to act on 
	 * @return the remaining number of period the emplacement can act on the vehicle
	 */
	public int actOnVehicle(ElectricalBike v);
	
	/**
	 * apply the action of the emplacement on the ClassicalBike
	 * @param v the vehicle to act on 
	 * @return the remaining number of period the emplacement can act on the vehicle
	 */
	public int actOnVehicle(ClassicalBike v);
	
	/**
	 * set the current vehicle in the emplacement
	 * @param v the vehicle to put in the emplacement 
	 * @throws IllegalStateException if there is already a vehicle in the emplacement
	 */
	public void setVehicle(Vehicle v) throws IllegalStateException;
		
	/**
	 * remove and get the vehicle in the emplacement 
	 * @return the current vehicle in the emplacement 
	 * @throws IllegalStateException if there is no vehicle in the emplacement
	 */
	public Vehicle removeVehicle() throws IllegalStateException;
	
	/**
	 * get the vehicle in the emplacement, null if the emplacement is empty
	 * @return the current vehicle in the emplacement 
	 */
	public Vehicle getVehicle();
	
	/**
	 * Returns true iff the emplacement contain a vehicle
	 * @return true iff the emplacement contain a vehicle
	 */
	public Boolean isUsed();
}
