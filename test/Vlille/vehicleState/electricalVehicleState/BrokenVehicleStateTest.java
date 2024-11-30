package Vlille.vehicleState.electricalVehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.basicVehicleState.BrokenVehicleState;

public class BrokenVehicleStateTest {

	private VehicleState state;
	
	@BeforeEach
	public void before() {
		this.state = new BrokenVehicleState(new MockElectricalVehicle()) ;
	}
	
	@Test
	public void testIsUsableIsFalse() {
		assertFalse(this.state.isUsable());
	}
	
	@Test
	public void testUpdateDurabilitySuppressTheStateItselfWhenVehicleIsAtMaxDurability(){
		Vehicle v = this.state.getVehicle();
		v.setDurability(v.getMaxDurability());
		
		assertFalse(v.getVehicleState().containState(this.state));
	}

}
