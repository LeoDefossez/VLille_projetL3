package Vlille.controlCenter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import Vlille.ControlCenter;
import Vlille.RedistributionMethod;
import Vlille.Vehicle;
import Vlille.actor.Worker;
import Vlille.actor.worker.abstractWorker.Repairer;
import Vlille.vehicleState.basicVehicleState.MaintenanceVehicleState;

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
	public ControlCenterUnlimitedWorker(RedistributionMethod reacMethod) {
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
					key.getVehicleState().removeState(new MaintenanceVehicleState(key));
				}
			}
		}
	}

	@Override
	public void reactToAddDischargedState(Vehicle vehicle) {
		//Nothing
	}

	@Override
	public void reactToAddBrokenState(Vehicle vehicle) {
		if(! this.underMaintenanceVehicles.containsKey(vehicle)) {
			vehicle.getVehicleState().addState(new MaintenanceVehicleState(vehicle));
			this.underMaintenanceVehicles.put(vehicle ,new ArrayList<>());
		}
		this.underMaintenanceVehicles.get(vehicle).add(new Repairer());
	}

	@Override
	public void reactToAddStolenState(Vehicle vehicle) {
		this.removeVehicle(vehicle);	
	}

	@Override
	public void reactToAddMaintenanceState(Vehicle vehicle) {
		// Nothing
		
	}


}
