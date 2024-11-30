package Vlille.vehicle.bike;

import Vlille.Actor;
import Vlille.vehicle.Bike;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.basicVehicleState.StolenVehicleState;

/**
 * BikeEquipment class
 * Giving the common behavior between all BikeEquipments
 */
public class BikeEquipment implements Bike {
	
	/**
	 * the bike which is equipped with the BikeEquipement
	 */
	protected Bike bike;
	
	/**
	 * constructor a BikeEquipment, which is a decorator of bike
	 * @param bike, the bike which is equipped with the BikeEquipement
	 */
	protected BikeEquipment(Bike bike) {
		this.bike = bike;
	}
	
	@Override
	public boolean isUsable() {
		return this.bike.isUsable();
	}

	@Override
	public void use(int nbPeriod){
		this.bike.use(nbPeriod);
	}
	
	@Override
	public void steal() {
		this.bike.steal();
	}
	
	@Override
	public int acceptActor(Actor actor) {
		return this.bike.acceptActor(actor);
	}

	@Override
	public VehicleStateContainer getVehicleState() {
		return this.bike.getVehicleState();
	}

	@Override
	public String vehicleSpecificity() {
		return this.bike.vehicleSpecificity();
	}

	@Override
	public int getDurability() {
		return this.bike.getDurability();
	}

	@Override
	public void setDurability(int durability) {
		this.bike.setDurability(durability);
	}

	@Override
	public int getMaxDurability() {
		return this.bike.getMaxDurability();
	}

	@Override
	public boolean isDecoration(Bike bike) {
		return this.bike.isDecoration(bike) || bike.isDecoration(this.bike);
	}

	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof Bike)) {
			return false;
		}
		Bike b = (Bike) o;
		return b == this || b.isDecoration(this);
	}
	
	
	@Override
	public int getId() {
		return this.bike.getId();
	}
}
