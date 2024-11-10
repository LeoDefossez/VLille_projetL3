package Vlille.actor.vehicleEmplacement;

import Vlille.Vehicle;
import Vlille.actor.VehicleEmplacement;

/**
 * AbstractEmplacement class
 * Giving the common behavior between all Emplacements
 */
public abstract class AbstractEmplacement implements VehicleEmplacement {
	
	/**
	 * the current vehicle in the emplacement
	 */
	protected Vehicle vehicle;
	
	/**
	 * constructor of AbstractEmplacement
	 */
	protected AbstractEmplacement() {
		this.vehicle = null;
	}
	
	
	@Override
	public int actOnVehicle() {
		if(this.vehicle == null) {
			return 0;
		}
		return actOnVehicle(this.vehicle);
	}
	
	/**
	 * apply the action of the emplacement on the ElectricalBike
	 * @param v the vehicle to act on 
	 * @return the remaining number of period the emplacement can act on the vehicle
	 * @throws IllegalArgumentException if the vehicle given isn't the vehicle in the emplacement
	 */
	public int actOnVehicle(Vehicle v) throws IllegalArgumentException{
		if (v != this.vehicle) {
			throw new IllegalArgumentException("the given vehicle isn't the vehicle currently in the emplacement");
		}
		return v.acceptActor(this);
	}
	
	@Override
	public void setVehicle(Vehicle v) throws IllegalStateException{
		if (this.vehicle != null){
			throw new IllegalStateException("trying to set a vehicle in a used emplacement");
		}
		this.vehicle = v;
	}

	@Override
	public Vehicle removeVehicle() throws IllegalStateException {
		if (this.vehicle == null){
			throw new IllegalStateException("trying to remove a vehicle form an empty emplacement");
		}
		Vehicle v = this.vehicle;
		this.vehicle = null;	
		return v;
	}

	@Override
	public Vehicle getVehicle() {
		return this.vehicle;
	}
	
	@Override
	public Boolean isUsed() {
		return !(this.vehicle == null);
	}

}
