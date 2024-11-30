package Vlille.vehicleState.vehicleStateContainer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.VehicleStateContainerTest;
import Vlille.vehicleState.basicVehicleState.BrokenVehicleState;

public class BasicVehicleStateContainerTest extends VehicleStateContainerTest {


	@Override
	public VehicleStateContainer createContainer() {
		MockElectricalVehicle v = new MockElectricalVehicle();
		BasicVehicleStateContainer state = new BasicVehicleStateContainer(v);
		v.setVehicleState(state);
		return state;
	}
	
	
	@Test
	public void testUseAffectTheDurabilityOfTheVehicle() {
		MockElectricalVehicle v = (MockElectricalVehicle) this.container.getVehicle();
		int count = v.count_setDurablity;
		this.container.use(1);
		assertEquals(count +1 , v.count_setDurablity);
	}
	
	@Test
	public void testUpdateDurabilityAddBrokenStateWhenVehicleHasZeroDurability() {
		Vehicle v = this.container.getVehicle();
		v.setDurability(0);
		
		assertTrue(v.getVehicleState().containState(new BrokenVehicleState(v)));
	}

}
