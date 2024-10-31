package Vlille.worker;

import Vlille.Vehicle;
import Vlille.Worker;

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
