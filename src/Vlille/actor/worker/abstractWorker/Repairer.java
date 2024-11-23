package Vlille.actor.worker.abstractWorker;

import Vlille.actor.worker.AbstractWorker;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

/**
 * Repairer class
 * the Repairer is a worker that restore the durability of a damaged vehicle
 */
public class Repairer extends AbstractWorker {

	
	/**
	 * Constructor of Repairer
	 */
	public Repairer() {
		super();
	}
	
	@Override
	public int actOnVehicle(ElectricalBike v) {
		v.setDurability(v.getDurability() + 10);
		return Math.max(0, (v.getMaxDurability() - v.getDurability()) /10);
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		v.setDurability(v.getDurability() + 10);
		return Math.max(0, (v.getMaxDurability() - v.getDurability()) /10);
	}

}
