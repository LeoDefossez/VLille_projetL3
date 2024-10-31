package Vlille.vehicle;

import Vlille.Vehicle;

public abstract class VehicleState {
	
	/**
	 * the vehicle the state is related to
	 */
	protected Vehicle vehicle;
	
	
	
	/**
	 * Constructor of VehicleState
	 * @param vehicle, the vehicle the state is related to
	 */
	protected VehicleState(Vehicle vehicle ){
		this.vehicle = vehicle ;
	}
	
	/**
	 * Returns the vehicle associated to the state
	 * @return the vehicle associated to the state
	 */
	public Vehicle getVehicle() {
		return this.vehicle;
	}
	
	
	/**
	 * Returns True iff the state of the vehicle permit the Vehicle to be used
	 * @return True iff the state of the vehicle permit the Vehicle to be used
	 */
	public abstract boolean isUsable();
	
	/**
	 * apply the effect of being used to the vehicle
	 * @param nbPeriod the number of period the vehicle has been used
	 * @throws IllegalArgumentException when the period given is zero or negative
	 * @throws IllegalStateException if the vehicle is unusable
	 */
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException{
		if(! this.isUsable()) {
			throw new IllegalStateException("Unexpected use of \"use\" the Vehicle is not Usable");
		}
		if(nbPeriod <= 0) {
			throw new IllegalArgumentException("Period given is invalid. Expected a strictly positive period");
		}
		if(this.vehicle instanceof ElectricalVehicle){
			ElectricalVehicle v = (ElectricalVehicle) this.vehicle;
			v.setDurability(v.getBattery() - nbPeriod);
		}
		this.vehicle.setDurability(this.vehicle.getDurability() - nbPeriod);
	}
	
	
	
	/**
	 * set the new durability value of the vehicle
	 * @param durability, the new durability value of the vehicle
	 */
	public abstract void updateDurability();
	
	
	/**
	 * set the new battery value of the vehicle
	 * @param battery, the new battery value of the vehicle
	 * @throws IllegalStateException if the vehicle is not electrical
	 */
	public abstract void updateBattery() throws IllegalStateException;
	
}
