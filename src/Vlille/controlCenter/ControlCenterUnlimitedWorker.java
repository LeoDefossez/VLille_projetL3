package Vlille.controlCenter;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import Vlille.ControlCenter;
import Vlille.ReallocationMethod;
import Vlille.Vehicle;
import Vlille.actor.Worker;
import Vlille.actor.worker.abstractWorker.Repairer;
import Vlille.vehicle.vehicleState.VehicleUnusableState;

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
		this.underMaintenanceVehicles = new HashMap<>();
	}
	
	@Override
	protected void applyWorkerEffects() {
		//using a copy to make sure there is no interference on the used map when changing the state of a vehicle
		Map<Vehicle,Worker> copy = new HashMap<>(this.underMaintenanceVehicles);
		for(Entry<Vehicle, Worker> entry : copy.entrySet()) {
			int period = entry.getValue().actOnVehicle(entry.getKey());
			if (period == 0) {
				entry.getKey().getVehicleState().changeToNormalState();
			}
		}
	}

	@Override
	public void reactToNormalState(Vehicle vehicle) {
		Map<Vehicle,Worker> copy = new HashMap<>(this.underMaintenanceVehicles);
		for(Vehicle v : copy.keySet()) {
			if(v.equals(vehicle)) {
				this.underMaintenanceVehicles.remove(v);
			}
		}
	}

	@Override
	public void reactToDischargedState(Vehicle vehicle) {
		//Nothing
		//here we just let the bike recharges itself (hoping it is on an emplacement that can recharges it) 
	}

	@Override
	public void reactToBrokenState(Vehicle vehicle) {
		this.underMaintenanceVehicles.put(vehicle, new Repairer());
		vehicle.getVehicleState().changeToMaintenanceState();
	}

	@Override
	public void reactToStolenState(Vehicle vehicle) {
		this.removeVehicle(vehicle);
	}

	@Override
	public void reactToMaintenanceState(Vehicle vehicle) {
		//Nothing
	}

}
