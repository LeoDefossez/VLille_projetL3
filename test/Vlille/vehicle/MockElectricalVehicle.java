package Vlille.vehicle;

import Vlille.Vehicle;
import Vlille.Worker;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;

public class MockElectricalVehicle implements ElectricalVehicle {

	private VehicleState state;
	private int dura;
	private int battery;
	
	public MockElectricalVehicle() {
		dura = 5;
		battery = 5;
		state = new VehicleNormalState(this);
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
	public int acceptWorker(Worker worker) {
		return worker.actOnVehicle(this);
	}

	@Override
	public VehicleState getVehicleState() {
		return this.state;
	}
	
	public void setVehicleState(VehicleState s) {
		this.state = s;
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
		this.dura = durability;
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
		this.battery = battery;
	}
	
	@Override
	public boolean isDecoration(Vehicle vehicle) {
		return this == vehicle;
	}

}
