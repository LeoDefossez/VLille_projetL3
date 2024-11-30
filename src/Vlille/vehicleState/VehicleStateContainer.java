package Vlille.vehicleState;

import java.util.ArrayList;
import java.util.LinkedList;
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
		this.states =  new ArrayList<>();
	}
	
	@Override
	public void use(int nbPeriod) throws IllegalArgumentException{
		if(nbPeriod <= 0) {
			throw new IllegalArgumentException("the given period is not strictly positive");
		}
		
		List<VehicleState> temp = new LinkedList<>(this.states);
		for(VehicleState s : temp) {
			s.use(nbPeriod);
		}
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
		for (VehicleState s : this.states) {
			s.addObserver(obs);
		}
	}

	@Override
	public List<VehicleStateObserver> getObservers() {
		return this.observers;
	}
	
	@Override
	public void reactToAdd() {
		// Nothing
	}
	
	@Override
	public void updateDurability() {
		List<VehicleState> temp = new ArrayList<>(this.states);
		for(VehicleState s : temp) {
			s.updateDurability();
		}
	}
	
	@Override
	public void updateBattery() {
		List<VehicleState> temp = new ArrayList<>(this.states);
		for(VehicleState s : temp) {
			s.updateBattery();
		}
	}
	
	
	
	/**
	 * add the given state to the container
	 * @param state, the state to add in the container
	 * @throws IllegalArgumentException iff the vehicle of the given do not correspond to the vehicle of this state
	 */
	public void addState(VehicleState state) throws IllegalArgumentException{
		if(! state.getVehicle().equals(this.vehicle)) {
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
		List<VehicleState> temp = new ArrayList<>(this.states);
		
		for(VehicleState s : temp) {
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
