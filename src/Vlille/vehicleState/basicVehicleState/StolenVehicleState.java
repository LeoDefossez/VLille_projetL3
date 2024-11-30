package Vlille.vehicleState.basicVehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicleState.BasicVehicleState;
import Vlille.vehicleState.vehicleStateContainer.ElectricalVehicleStateContainer;

/**
 * StolenVehicleState class
 */
public class StolenVehicleState implements BasicVehicleState {

	/**
	 * the vehicle that the state describe
	 */
	protected Vehicle vehicle;
	
	/**
	 * all the observers on this state
	 */
	protected List<VehicleStateObserver> observers;
	
	/**
	 * constructor of StolenVehicleState
	 * @param v the vehicle the state describe
	 */
	public StolenVehicleState(Vehicle v) {
		//TODO
	}
	
	@Override
	public boolean isUsable() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateDurability() {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateBattery() {
		// TODO Auto-generated method stub

	}

	@Override
	public Vehicle getVehicle() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void addObserver(VehicleStateObserver obs) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void reactToAdd() {
		// TODO Auto-generated method stub
		
	}
	
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof StolenVehicleState)) {
			return false;
		}
		return true;
	}
}
