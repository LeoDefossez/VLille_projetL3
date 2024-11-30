package Vlille.vehicle.bike;

import java.util.concurrent.atomic.AtomicInteger;

import Vlille.vehicle.Bike;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.basicVehicleState.StolenVehicleState;
import Vlille.vehicleState.vehicleStateContainer.BasicVehicleStateContainer;

/**
 * AbstractBike class
 * Giving the common behavior between all Bikes
 */
public abstract class AbstractBike implements Bike {
	
	/**
	 * counter to create unique id for vehicles
	 */
	private static final AtomicInteger counter = new AtomicInteger();
	
	/**
	 * the id of the vehicle
	 */
    private final int id;
	
	
	/**
	 * the current durability of the Bike
	 */
	protected int durability;
	/**
	 * the current State of the Bike
	 */
	protected VehicleStateContainer state;
	
	
	/**
	 * Constructor of BikeFrame.
	 * The current durability is set to the maximum durability of the Bike
	 * And initialize it's state with a functional state common between all vehicle .
	 */
	protected AbstractBike() {
		this.durability = this.getMaxDurability();
		this.state = new BasicVehicleStateContainer(this);

		this.id = counter.incrementAndGet();
	}
	
	
	@Override
	public boolean isUsable() {
		return this.state.isUsable();
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException{
		if(! this.isUsable()) {
			throw new IllegalStateException("the vehicle is not usable");
		}
		
		//Exceptions will be throws in the method use of VehicleState
		this.state.use(nbPeriod);
	}
	
	@Override
	public void steal() {
		this.state.addState(new StolenVehicleState(this));
	}
	
	
	@Override
	public VehicleStateContainer getVehicleState() {
		return this.state;
	}

	@Override
	public int getDurability() {
		return this.durability;
	}

	@Override
	public void setDurability(int durability) {
		this.durability = Math.max(durability, 0);
		this.state.updateDurability();
	}
	
	@Override
	public boolean isDecoration(Bike bike) {
		return this.equals(bike) || bike.isDecoration(this);
	}
	
	@Override
	public String vehicleSpecificity() {
		return "(ID : " + this.getId() + ")";
	}
	
	@Override
	public int getId() {
		return this.id;
	}

}
