package Vlille.worker;

import Vlille.Vehicle;
import Vlille.Worker;

/**
 * AbstractWorker class
 * Giving the common behavior between all Workers
 */
public abstract class AbstractWorker implements Worker {
	
	/**
	 * constructor of AbstractWorker
	 */
	protected AbstractWorker() {
		
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		return v.acceptWorker(this);
	}

}
