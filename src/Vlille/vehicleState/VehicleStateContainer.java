package Vlille.vehicleState;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.VehicleStateObserver;

/**
 * container of vehicles states
 */
public abstract class VehicleStateContainer implements VehicleState {
	
	/**
	 * all the states contained
	 */
	protected List<VehicleState> states;
	
	/**
	 * the vehicle that the state describe
	 */
	protected Vehicle vehicle;
	
	/**
	 * all the observers on this state
	 */
	protected List<VehicleStateObserver> observers;
	
	/**
	 * constructor of VehicleStateContainer
	 * @param v the vehicle the state describe
	 */
	protected VehicleStateContainer(Vehicle v) {
		//TODO
	}
	
	
	@Override
	public boolean isUsable() {
		// TODO Auto-generated method stub
		return false;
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
		//TODO
	}
	
	/**
	 * add the given state to the container
	 * @param state, the state to add in the container
	 */
	public void addState(VehicleState state) {
		//TODO
	}
	
	/**
	 * remove the given state from the container
	 * @param state, the state to remove from the container
	 * @throws IllegalStateException if the given state isn't in the container
	 */
	public void removeState(VehicleState state) throws IllegalStateException {
		//TODO
	}
	
	/**
	 * Returns true iff the state is contained
	 * @param state the state to find in the container
	 * @return true iff the state is contained
	 */
	public boolean containState(VehicleState state) {
		//TODO
		return false;
	}
	
	
}
