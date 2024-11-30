package Vlille.vehicleState.vehicleStateContainer;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.electricalVehicleState.DischargedVehicleState;

/**
 * container of electrical vehicles states
 */
public class ElectricalVehicleStateContainer extends VehicleStateContainer {
	
	/**
	 * constructor of ElectricalVehicleStateContainer
	 * @param v the vehicle the state describe
	 */
	public ElectricalVehicleStateContainer(Vehicle v) {
		super(v);
	}

	@Override
	public void use(int nbPeriod) {
		super.use(nbPeriod);
		//the vehicle should be electrical
		ElectricalVehicle v = (ElectricalVehicle) this.vehicle ;
		v.setBattery(v.getBattery() - nbPeriod);
	}

	@Override
	public void updateDurability() {
		super.updateDurability();
	}

	@Override
	public void updateBattery() {
		super.updateBattery();
		if(((ElectricalVehicle) this.vehicle).getBattery() == 0) {
			this.vehicle.getVehicleState().addState(new DischargedVehicleState(this.vehicle));
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if(! (o instanceof ElectricalVehicleStateContainer)) {
			return false;
		}
		return true;
	}

}
