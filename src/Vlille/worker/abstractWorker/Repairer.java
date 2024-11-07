package Vlille.worker.abstractWorker;

import Vlille.Vehicle;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.worker.AbstractWorker;

public class Repairer extends AbstractWorker {

	
	/**
	 * Constructor of Repairer
	 */
	public Repairer() {
		super();
	}
	
	@Override
	public int actOnVehicle(ElectricalBike v) {
		v.setDurability(v.getMaxDurability());
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		v.setDurability(v.getMaxDurability());
		return 0;
	}

}
