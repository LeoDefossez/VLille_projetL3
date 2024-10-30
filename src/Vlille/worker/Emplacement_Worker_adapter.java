package Vlille.worker;

import Vlille.Vehicle;
import Vlille.VehicleEmplacement;
import Vlille.Worker;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public class Emplacement_Worker_adapter implements Worker {
	
	/**
	 * the emplacement to adapt as a worker
	 */
	private VehicleEmplacement emplacement;
	
	/**
	 * constructor of Emplacement_Worker_adapter
	 * @param e, the emplacement to use as a worker
	 */
	public Emplacement_Worker_adapter(VehicleEmplacement e) {
		//TODO
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		// TODO Auto-generated method stub
		return 0;
	}

}
