package Vlille.vehicleState;

import java.util.ArrayList;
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
		this.vehicle = v;
		this.observers = new ArrayList<>();
	}
	
	
	@Override
	public boolean isUsable() {
		for(VehicleState s : this.states) {
			if(! s.isUsable()) {
				return false;
			}
		}
		return true;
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
		// Nothing
	}
	
	/**
	 * add the given state to the container
	 * @param state, the state to add in the container
	 * @throws IllegalArgumentException iff the vehicle of the given do not correspond to the vehicle of this state
	 */
	public void addState(VehicleState state) throws IllegalArgumentException{
		if(! this.vehicle.equals(state.getVehicle())) {
			throw new IllegalArgumentException("the vehicle of the given state is not the same as the vehicle of this state");
		}
		
		this.states.add(state);
		for(VehicleStateObserver obs : this.observers) {
			state.addObserver(obs);
		}
		state.reactToAdd();
	}
	
	/**
	 * remove the given state from the container
	 * @param state, the state to remove from the container
	 */
	public void removeState(VehicleState state){
		
		for(VehicleState s : this.states) {
			if(s.equals(state)) {
				this.states.remove(s);
			}
			else if(s instanceof VehicleStateContainer) {
				((VehicleStateContainer) s).removeState(state); ;
			}
		}
	}
	
	/**
	 * Returns true iff the state is contained
	 * @param state the state to find in the container
	 * @return true iff the state is contained
	 */
	public boolean containState(VehicleState state) {
		for(VehicleState s : this.states) {
			if(s.equals(state)) {
				return true;
			}
			else if(s instanceof VehicleStateContainer) {
				if(((VehicleStateContainer) s).containState(state)) {
					return true;
				}
			}
		}
		return false;
	}
	
	
}
