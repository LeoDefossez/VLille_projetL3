package Vlille.vehicleState.electricalVehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.VehicleState;
import Vlille.vehicle.MockElectricalVehicle;

public class DischargedVehicleStateTest {

	private VehicleState state;
	
	@BeforeEach
	public void before() {
		this.state = new DischargedVehicleState(new MockElectricalVehicle()) ;
	}
	
	@Test
	public void testIsUsableIsFalse() {
		assertFalse(this.state.isUsable());
	}
	
	@Test
	public void testUpdateBatterySuppressTheStateItselfWhenVehicleIsAtMaxBattery(){
		MockElectricalVehicle v = (MockElectricalVehicle) this.state.getVehicle();
		v.setBattery(v.getMaxBattery());
		
		assertFalse(v.getVehicleState().containState(this.state));
	}
}
