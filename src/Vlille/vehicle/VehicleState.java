package Vlille.vehicle;

import java.util.List;

import Vlille.Vehicle;
import Vlille.VehicleStateObserver;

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
		this.updateAll();
		//TODO
	}
	
	/**
	 * Constructor of VehicleState
	 * And activate all updates on the state of the vehicle to make sure the current state is right
	 * @param vehicle, the vehicle the state is related to
	 * @param observers, the list of observer of this states
	 */
	protected VehicleState(Vehicle vehicle, List<VehicleStateObserver> observers){
		//TODO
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
		//TODO
	}
	
	/**
	 * get all observer on the VehicleState
	 * @return all observers on the VehicleState
	 */
	public List<VehicleStateObserver> getObservers() {
		//TODO
		return null;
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
	 * set the new durability value of the vehicle
	 */
	public abstract void updateDurability();
	
	
	/**
	 * set the new battery value of the vehicle
	 * @throws IllegalStateException if the vehicle is not electrical
	 */
	public void updateBattery() throws IllegalStateException{
		if(!(this.vehicle instanceof ElectricalVehicle)) {
			throw new IllegalStateException("the vehicle isn't a ElectricalVehicle, this method souldn't be invoked");
		}
		this.updateBatteryAux();
	}
	
	/**
	 * set the new battery value of the vehicle considering the vehicle is known to be Electrical
	 */
	public abstract void updateBatteryAux();
	
	/**
	 * make the State go to a NormalState
	 * conserving all observers
	 */
	public void changeToNormalState() {
		//TODO
	}
	
	/**
	 * make the State go to a BrokenState
	 * conserving all observers
	 */
	public void changeToBrokenState(){
		//TODO
	}
	
	/**
	 * make the State go to a DischargedState
	 * conserving all observers
	 */
	public void changeToDischargedState(){
		//TODO
	}
	
	/**
	 * make the State go to a MaintenanceState
	 * conserving all observers
	 */
	public void changeToMaintenanceState(){
		//TODO
	}
	
	/**
	 * make the State go to a StolenState
	 * conserving all observers
	 */
	public void changeToStolenState(){
		//TODO
	}
	
}
