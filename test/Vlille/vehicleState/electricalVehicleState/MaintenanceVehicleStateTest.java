package Vlille.vehicleState.electricalVehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.VehicleState;
import Vlille.VehicleStatesTest;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.basicVehicleState.MaintenanceVehicleState;

public class MaintenanceVehicleStateTest extends VehicleStatesTest{

	@Override
	protected VehicleState createVehicleState() {
		return new MaintenanceVehicleState(new MockElectricalVehicle());
	}
	
	@Test
	public void testIsUsableIsFalse() {
		assertFalse(this.state.isUsable());
	}


}
