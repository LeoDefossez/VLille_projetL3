package Vlille.vehicle.bike;

import java.util.concurrent.atomic.AtomicInteger;

import Vlille.Actor;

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
	public ClassicalBike() {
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

	@Override
	public boolean equals(Object o) {
		if(! (o instanceof ClassicalBike)) {
			return false;
		}
		ClassicalBike b = (ClassicalBike) o;
		return b.getId() == this.getId();
	}

}
