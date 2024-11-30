package Vlille.vehicle.bike;

import Vlille.Actor;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicleState.vehicleStateContainer.ElectricalVehicleStateContainer;

/**
 * ElectricalBike class
 * Represent the electrical bikes
 */
public class ElectricalBike extends AbstractBike implements ElectricalVehicle {
	
	/**
	 * the max durability of every ElectricalBike
	 */
	public static final int DURABILITY_MAX = 40; 
	
	/**
	 * the max battery of every ElectricalBike
	 */
	public static final int BATTERY_MAX = 30; 
	
	/**
	 * the current battery of the ElectricalBike
	 */
	protected int battery;
	
	/**
	 * constructor of ElectricalBike
	 * Initialize the durability and max durability with the attribute ElectricalBike.DURABILITY_MAX
	 * Initialize the battery and max battery with the attribute ElectricalBike.BATTERY_MAX
	 * Initialize it's state with a functional state common between all vehicle and the state common with every electrical vehicles.
	 */
	public ElectricalBike() {
		super();
		this.battery = this.getMaxBattery();
		this.state.addState(new ElectricalVehicleStateContainer(this));
	}
	
	
	
	@Override
	public int acceptActor(Actor actor) {
		return actor.actOnVehicle(this);
	}
	
	@Override
	public String vehicleSpecificity() {
		return super.vehicleSpecificity() + " ElectricalBike";
	}
	

	@Override
	public int getBattery() {
		return this.battery;
	}

	@Override
	public int getMaxBattery() {
		return ElectricalBike.BATTERY_MAX;
	}


	@Override
	public int getMaxDurability() {
		return ElectricalBike.DURABILITY_MAX;
	}

	@Override
	public void setBattery(int battery) {
		this.battery = Math.min(this.getMaxBattery(),Math.max(battery, 0));
		this.state.updateBattery();
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof ElectricalBike)) {
			return false;
		}
		ElectricalBike b = (ElectricalBike) o;
		return b.getId() == this.getId();
	}

}
