package Vlille.worker.abstractWorker;

import Vlille.Vehicle;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.worker.AbstractWorker;

public class Repairer extends AbstractWorker {
	
	public static final int EFFICIENCY = 3;
	
	/**
	 * Constructor of Repairer
	 */
	public Repairer() {
		super();
	}
	
	/**
	 * Returns the number of period remaining to finish the work
	 * @param v the vehicle to work on 
	 * @return the number of period remaining to finish the work
	 */
	private int remainingPeriod(Vehicle v) {
		return (int) (Math.ceil((v.getMaxDurability() - v.getDurability())/EFFICIENCY));
	}
	
	@Override
	public int actOnVehicle(ElectricalBike v) {
		v.setDurability(v.getDurability() + EFFICIENCY);
		return remainingPeriod(v);
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		v.setDurability(v.getDurability() + EFFICIENCY);
		return remainingPeriod(v);
	}

}
