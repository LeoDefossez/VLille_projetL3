package Vlille.vehicle.bike;

import Vlille.ActorOnVehicle;
import Vlille.VehicleState;
import Vlille.vehicle.Bike;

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
		//TODO
	}
	
	@Override
	public boolean isUsable() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void use(int nbPeriod) {
		// TODO Auto-generated method stub

	}
	@Override
	public void accept(ActorOnVehicle actor) {
		// TODO Auto-generated method stub
	}

	@Override
	public VehicleState getVehicleState() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String vehicleSpecificity() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setDurability(int durability) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getMaxDurability() {
		// TODO Auto-generated method stub
		return 0;
	}

	

}
