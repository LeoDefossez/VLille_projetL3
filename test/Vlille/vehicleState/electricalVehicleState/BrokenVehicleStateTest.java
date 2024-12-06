package Vlille.vehicleState.electricalVehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.VehicleState;
import Vlille.VehicleStatesTest;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.basicVehicleState.BrokenVehicleState;

public class BrokenVehicleStateTest extends VehicleStatesTest{
	
	@Override
	protected VehicleState createVehicleState() {
		return new BrokenVehicleState(new MockElectricalVehicle());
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
