package Vlille.vehicle.bike;

import Vlille.Actor;
import Vlille.actor.Worker;

/**
 * ClassicalBike class
 * Represent the classical bikes
 */
public class ClassicalBike extends AbstractBike {
	
	/**
	 * the max durability of every ClassicalBike
	 */
	public static final int DURABILITY_MAX = 400;
	
	/**
	 * constructor of ClassicalBike
	 * Initialize the durability and max durability with the attribute ClassicalBike.DURABILITY_MAX
	 * Initialize it's state with a functional state common between all vehicle.
	 */
	protected ClassicalBike() {
		super();
	}
	
	@Override
	public int acceptActor(Actor actor) {
		return actor.actOnVehicle(this);
	}

	@Override
	public String vehicleSpecificity() {
		return "ClassicalBike";
	}

	@Override
	public int getMaxDurability() {
		return ClassicalBike.DURABILITY_MAX;
	}

	


}
