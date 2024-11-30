package Vlille.vehicleState.electricalVehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.VehicleState;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.basicVehicleState.MaintenanceVehicleState;

public class MaintenanceVehicleStateTest {

	private VehicleState state;
	
	@BeforeEach
	public void before() {
		this.state = new MaintenanceVehicleState(new MockElectricalVehicle()) ;
	}
	
	@Test
	public void testIsUsableIsFalse() {
		assertFalse(this.state.isUsable());
	}


}
