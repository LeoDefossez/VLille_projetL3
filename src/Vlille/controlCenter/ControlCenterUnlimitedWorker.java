package Vlille.controlCenter;

import java.util.Map;

import Vlille.ControlCenter;
import Vlille.ReallocationMethod;
import Vlille.Vehicle;
import Vlille.actor.Worker;

/**
 * controlCenterUnlimitedWorker class
 * a control center that handle the vehicle with unlimited workers
 */
public class ControlCenterUnlimitedWorker extends ControlCenter {
	
	/**
	 * the vehicle currently under maintenance
	 */
	protected Map<Vehicle,Worker> underMaintenanceVehicles;
	
	
	/**
	 * Constructor of controlCenter with unlimited workers
	 * @param reacMethod the method used to reallocate vehicles in between stations
	 */
	public ControlCenterUnlimitedWorker(ReallocationMethod reacMethod) {
		super(reacMethod);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	protected void applyWorkerEffects() {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToNormalState(Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToDischargedState(Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToBrokenState(Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToStolenState(Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

	@Override
	public void reactToMaintenanceState(Vehicle vehicle) {
		// TODO Auto-generated method stub

	}

}
