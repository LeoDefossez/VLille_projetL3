package Vlille.actor.vehicleEmplacement;

import Vlille.Vehicle;
import Vlille.actor.VehicleEmplacement;
import Vlille.actor.Worker;
import Vlille.actor.worker.abstractWorker.Emplacement_Worker_adapter;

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
	
	/**
	 * apply the action of the emplacement on the ElectricalBike
	 * @param v the vehicle to act on 
	 * @return the remaining number of period the emplacement can act on the vehicle
	 */
	public int actOnVehicle(Vehicle v) {
		Worker w = new Emplacement_Worker_adapter(this);
		return w.actOnVehicle(v);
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
