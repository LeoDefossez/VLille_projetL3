package Vlille.controlCenter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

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
	protected Map<Vehicle,List<Worker>> underMaintenanceVehicles;
	
	
	/**
	 * Constructor of controlCenter with unlimited workers
	 * @param reacMethod the method used to reallocate vehicles in between stations
	 */
	public ControlCenterUnlimitedWorker(ReallocationMethod reacMethod) {
		super(reacMethod);
		this.underMaintenanceVehicles = new HashMap<>();
	}
	
	@Override
	protected void applyWorkerEffects() {
		//using a copy to make sure there is no interference on the used map when changing the state of a vehicle
		Map<Vehicle,List<Worker>> copy = new HashMap<>(this.underMaintenanceVehicles);
		for(Entry<Vehicle, List<Worker>> entry : copy.entrySet()) {
			int period = entry.getValue().get(0).actOnVehicle(entry.getKey());
			//if the period is zero, remove the first worker
			if (period == 0) {
				Vehicle key = entry.getKey();
				this.underMaintenanceVehicles.get(key).remove(0);
				//if no more worker on the vehicle, remove the vehicle from the vehicle underMaintenance
				if(this.underMaintenanceVehicles.get(key).size() == 0) {
					this.underMaintenanceVehicles.remove(key);
				}
			}
		}
	}

	@Override
	public void reactToAddDischargedState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reactToAddBrokenState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reactToAddStolenState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reactToAddMaintenanceState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}


}
