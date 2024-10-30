package Vlille.vehicle.bike;

import Vlille.Worker;
import Vlille.vehicle.ElectricalVehicle;

public class ElectricalBike extends BikeFrame implements ElectricalVehicle {
	
	/**
	 * the max durability of every ElectricalBike
	 */
	public static final int DURABILITY_MAX = 0; //TODO
	
	/**
	 * the max battery of every ElectricalBike
	 */
	public static final int BATTERY_MAX = 0; //TODO
	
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
	protected ElectricalBike() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String vehicleSpecificity() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public void accept(Worker worker) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getBattery() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getMaxBattery() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void recharge(int battery) {
		// TODO Auto-generated method stub

	}

	@Override
	public void discharge(int battery) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getMaxDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setBattery(int battery) {
		// TODO Auto-generated method stub
		
	}

}
