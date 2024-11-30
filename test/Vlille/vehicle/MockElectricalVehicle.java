package Vlille.vehicle;

import Vlille.Actor;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.vehicleStateContainer.BasicVehicleStateContainer;
import Vlille.vehicleState.vehicleStateContainer.ElectricalVehicleStateContainer;

public class MockElectricalVehicle implements ElectricalVehicle {

	private VehicleStateContainer state;
	private int dura;
	private int battery;
	

	public int count_setDurablity;
	public int count_setBattery;
	
	public MockElectricalVehicle() {
		this.dura = 5;
		this.battery = 5;
		this.state = new BasicVehicleStateContainer(this);
		this.state.addState(new ElectricalVehicleStateContainer(this));
		
		this.count_setDurablity = 0;
		this.count_setBattery = 0;
		
	}
	
	
	@Override
	public boolean isUsable() {
		return this.state.isUsable();
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		this.state.use(nbPeriod);
	}

	@Override
	public int acceptActor(Actor actor) {
		return actor.actOnVehicle(this);
	}

	@Override
	public VehicleStateContainer getVehicleState() {
		return this.state;
	}

	@Override
	public String vehicleSpecificity() {
		return "";
	}

	@Override
	public int getDurability() {
		return dura;
	}

	@Override
	public void setDurability(int durability) {
		this.dura = Math.max(0, durability);
		this.count_setDurablity++;
		this.state.updateDurability();
	}

	@Override
	public int getMaxDurability() {
		return 5;
	}

	@Override
	public int getBattery() {
		return this.battery;
	}

	@Override
	public int getMaxBattery() {
		return 5;
	}

	@Override
	public void setBattery(int battery) {
		this.battery = Math.max(0, battery);
		this.count_setBattery++;;
		this.state.updateBattery();
	}


	@Override
	public int getId() {
		return 0;
	}


	@Override
	public void steal() {
		// TODO Auto-generated method stub
		
	}
	
	public void setVehicleState(VehicleStateContainer state) {
		this.state = state;
	}
}
