package Vlille.vehicle.vehicleState;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockClassicalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.VehicleStateTest;

public abstract class VehicleUsableStateTest extends VehicleStateTest {

	@Test
	public void testUseReduceDurabilityForClassicalVehicles() {
		Vehicle v = new MockClassicalVehicle();
		VehicleState s = this.createState(v);
		int dura = v.getDurability();
		s.use(1);
		assertNotEquals(dura, v.getDurability());
	}
	
	@Test
	public void testUseReduceDurabilityANDBatteryForElectricalVehicles() {
		ElectricalVehicle v = new MockElectricalVehicle();
		VehicleState s = this.createState(v);
		
		int dura = v.getDurability();
		int bat = v.getBattery();
		s.use(1);
		assertNotEquals(dura, v.getDurability());
		assertNotEquals(bat, v.getBattery());
	}

}
