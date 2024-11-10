package Vlille.vehicle;

import java.util.ArrayList;
import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.vehicleUnusableState.*;
import Vlille.vehicle.vehicleState.vehicleUsableState.*;

/**
 * VehicleState class
 * Giving the common behavior between all VehicleStates
 */
public abstract class VehicleState {
	
	/**
	 * the vehicle the state is related to
	 */
	protected Vehicle vehicle;
	
	/**
	 * the list of observer of this state
	 */
	protected List<VehicleStateObserver> observers;
	
	/**
	 * Constructor of VehicleState
	 * And activate all updates on the state of the vehicle to make sure the current state is right
	 * Set the list of observer to an empty list
	 * @param vehicle, the vehicle the state is related to
	 */
	protected VehicleState(Vehicle vehicle){
		this.vehicle = vehicle;
		this.observers = new ArrayList<>();
		this.updateAll();
	}
	
	/**
	 * Constructor of VehicleState
	 * And activate all updates on the state of the vehicle to make sure the current state is right
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	protected VehicleState(Vehicle vehicle, List<VehicleStateObserver> observers){
		this.vehicle = vehicle;
		this.observers = observers;
		this.updateAll();
	}
	
	/**
	 * Returns the vehicle associated to the state
	 * @return the vehicle associated to the state
	 */
	public Vehicle getVehicle() {
		return this.vehicle;
	}
	
	/**
	 * add an observer on the VehicleState
	 * @param observer, the new observer on the state
	 */
	public void addObserver(VehicleStateObserver observer) {
		this.observers.add(observer);
	}
	
	/**
	 * get all observer on the VehicleState
	 * @return all observers on the VehicleState
	 */
	public List<VehicleStateObserver> getObservers() {
		return this.observers;
	}
	
	
	/**
	 * apply the effect of being used to the vehicle
	 * @param nbPeriod the number of period the vehicle has been used
	 * @throws IllegalArgumentException when the period given is zero or negative
	 * @throws IllegalStateException if the vehicle is unusable
	 */
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException{
		if(nbPeriod <= 0) {
			throw new IllegalArgumentException("Period given is invalid. Expected a strictly positive period");
		}
		if(! this.isUsable()) {
			throw new IllegalStateException("Unexpected use of \"use\" the Vehicle is not Usable");
		}
		if(this.vehicle instanceof ElectricalVehicle){
			ElectricalVehicle v = (ElectricalVehicle) this.vehicle;
			v.setBattery(v.getBattery() - nbPeriod);
		}
		this.vehicle.setDurability(this.vehicle.getDurability() - nbPeriod);
	}
	
	/**
	 * activate all updates on the state of the vehicle to make sure the current state is right
	 */
	public void updateAll() {
		this.updateDurability();
		try {
			this.updateBattery();
		}catch (IllegalStateException e) {}
	}
	
	
	/**
	 * Returns True iff the state of the vehicle permit the Vehicle to be used
	 * @return True iff the state of the vehicle permit the Vehicle to be used
	 */
	public abstract boolean isUsable();
	
	/**
	 * update the state if the durability value of the vehicle correspond to another state
	 */
	public abstract void updateDurability();
	
	/**
	 * update the state if the battery value of the vehicle correspond to another state
	 * @throws IllegalStateException if the vehicle is not electrical
	 */
	public void updateBattery() throws IllegalStateException{
		if(!(this.vehicle instanceof ElectricalVehicle)) {
			throw new IllegalStateException("the vehicle isn't a ElectricalVehicle, this method souldn't be invoked");
		}
		this.updateBatteryAux();
	}
	
	/**
	 * update the state if the battery value of the vehicle correspond to another state
	 * considering the vehicle is known to be Electrical
	 */
	public abstract void updateBatteryAux();
	
	/**
	 * make the State go to a NormalState
	 * conserving all observers
	 */
	public void changeToNormalState() {
		this.vehicle.setVehicleState(new VehicleNormalState(this.vehicle, this.observers));
	}
	
	/**
	 * make the State go to a BrokenState
	 * conserving all observers
	 */
	public void changeToBrokenState(){
		this.vehicle.setVehicleState(new VehicleBrokenState(this.vehicle, this.observers));
	}
	
	/**
	 * make the State go to a DischargedState
	 * conserving all observers
	 */
	public void changeToDischargedState(){
		this.vehicle.setVehicleState(new VehicleDischargedState(this.vehicle, this.observers));
	}
	
	/**
	 * make the State go to a MaintenanceState
	 * conserving all observers
	 */
	public void changeToMaintenanceState(){
		this.vehicle.setVehicleState(new VehicleMaintenanceState(this.vehicle, this.observers));
	}
	
	/**
	 * make the State go to a StolenState
	 * conserving all observers
	 */
	public void changeToStolenState(){
		this.vehicle.setVehicleState(new VehicleStolenState(this.vehicle, this.observers));
	}
	
}
