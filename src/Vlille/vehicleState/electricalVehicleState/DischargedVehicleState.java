package Vlille.vehicleState.electricalVehicleState;

import java.util.ArrayList;
import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicleState.ElectricalVehicleState;

/**
 * DischargedVehicleState class
 */
public class DischargedVehicleState implements ElectricalVehicleState {

	/**
	 * the vehicle that the state describe
	 */
	protected Vehicle vehicle;
	
	/**
	 * all the observers on this state
	 */
	protected List<VehicleStateObserver> observers;
	
	/**
	 * constructor of DischargedVehicleState
	 * @param v the vehicle the state describe
	 */
	public DischargedVehicleState(Vehicle v) {
		this.vehicle = v;
		this.observers = new ArrayList<>();
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		// Nothing
	}

	@Override
	public void updateDurability() {
		// Nothing
	}

	@Override
	public void updateBattery() {
		// the vehicle should be electrical to have that state
		ElectricalVehicle v = (ElectricalVehicle) this.vehicle;
		if(v.getBattery() == v.getMaxBattery()) {
			this.vehicle.getVehicleState().removeState(this);
		}
	}

	@Override
	public Vehicle getVehicle() {
		return this.vehicle;
	}

	@Override
	public void addObserver(VehicleStateObserver obs) {
		this.observers.add(obs);
	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		return this.observers;
	}

	@Override
	public void reactToAdd() {
		for(VehicleStateObserver obs : this.observers) {
			obs.reactToAddDischargedState(vehicle);
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof DischargedVehicleState)) {
			return false;
		}
		return true;
	}

}
