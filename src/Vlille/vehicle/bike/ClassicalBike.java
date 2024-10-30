package Vlille.vehicle.bike;

import Vlille.Worker;

public class ClassicalBike extends BikeFrame {
	
	/**
	 * the max durability of every ClassicalBike
	 */
	public static final int DURABILITY_MAX = 0; //TODO
	
	/**
	 * constructor of ClassicalBike
	 * Initialize the durability and max durability with the attribute ClassicalBike.DURABILITY_MAX
	 * Initialize it's state with a functional state common between all vehicle.
	 */
	protected ClassicalBike() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void accept(Worker worker) {
		// TODO Auto-generated method stub

	}

	@Override
	public String vehicleSpecificity() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getMaxDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

	


}
