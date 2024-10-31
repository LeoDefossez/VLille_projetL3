package Vlille.vehicle.vehicleState.vehicleUnusableState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.vehicleState.VehicleUnusableStateTest;

class VehicleBrokenStateTest extends VehicleUnusableStateTest {

	private ElectricalVehicle elecV;
	private VehicleState elecState;
	
	@BeforeEach
	public void before() {
		super.before();
		this.elecV = new MockElectricalVehicle();
		this.elecState = new VehicleBrokenState(this.elecV);
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleBrokenState(v) ;
	}


	@Test
	public void testUpdateDurabilityChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
		this.elecState.updateDurability();
		assertNotEquals(this.elecState, elecV.getVehicleState());
	}
	
	
	@Test
	public void testUpdateBatteryDoNotChangeStateWhenBatteryIsNotZero() {
		this.elecV.setBattery(1);
		this.elecState.updateBattery();
		assertEquals(this.elecState, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateBatteryChangeStateWhenBatteryIsZero() {
		this.elecV.setBattery(0);
		this.elecState.updateBattery();
		assertNotEquals(this.elecState, elecV.getVehicleState());
	}
	

}
