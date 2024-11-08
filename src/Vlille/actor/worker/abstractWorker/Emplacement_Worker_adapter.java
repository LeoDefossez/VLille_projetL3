package Vlille.actor.worker.abstractWorker;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.worker.AbstractWorker;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * Emplacement_Worker_adapter
 * an adapter to permit emplacements to act like a worker
 */
public class Emplacement_Worker_adapter extends AbstractWorker {
	
	/**
	 * the emplacement to adapt as a worker
	 */
	private VehicleEmplacement emplacement;
	
	/**
	 * constructor of Emplacement_Worker_adapter
	 * @param e, the emplacement to use as a worker
	 */
	public Emplacement_Worker_adapter(VehicleEmplacement e) {
		this.emplacement = e;
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		return this.emplacement.actOnVehicle(v);
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		return this.emplacement.actOnVehicle(v);
	}

}
