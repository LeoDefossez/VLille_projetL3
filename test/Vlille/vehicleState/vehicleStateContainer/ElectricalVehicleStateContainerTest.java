package Vlille.vehicleState.vehicleStateContainer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.VehicleState;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicleState.VehicleStateContainer;
import Vlille.vehicleState.VehicleStateContainerTest;
import Vlille.vehicleState.electricalVehicleState.DischargedVehicleState;

public class ElectricalVehicleStateContainerTest extends VehicleStateContainerTest {


	@Override
	public VehicleState createVehicleState() {
		MockElectricalVehicle v = new MockElectricalVehicle();
		ElectricalVehicleStateContainer state = new ElectricalVehicleStateContainer(v);
		v.setVehicleState(state);
		return state;
	}
	
	@Test
	public void testUseAffectTheBatteryOfTheVehicle() {
		MockElectricalVehicle v = (MockElectricalVehicle) this.container.getVehicle();
		int count = v.count_setBattery;
		this.container.use(1);
		assertEquals(count +1 , v.count_setBattery);
	}
	
	@Test
	public void testUpdateBatteryAddDischargedStateWhenVehicleHasZeroBattery() {
		ElectricalVehicle v = (ElectricalVehicle) this.container.getVehicle();
		v.setBattery(0);
		
		assertTrue(v.getVehicleState().containState(new DischargedVehicleState(v)));
	}

}
