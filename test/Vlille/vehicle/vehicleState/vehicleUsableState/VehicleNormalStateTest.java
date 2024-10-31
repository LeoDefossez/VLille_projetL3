package Vlille.vehicle.vehicleState.vehicleUsableState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.vehicleState.VehicleUsableStateTest;

class VehicleNormalStateTest extends VehicleUsableStateTest {
	private ElectricalVehicle elecV;
	private VehicleState elecState;
	
	@BeforeEach
	public void before() {
		super.before();
		this.elecV = new MockElectricalVehicle();
		this.elecState = new VehicleNormalState(this.elecV);
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleNormalState(v) ;
	}


	@Test
	public void testUpdateDurabilityDoNotChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
		this.elecState.updateDurability();
		assertEquals(this.elecState, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateDurabilityChangeStateWhenDurabilityIsZero() {
		this.elecV.setDurability(0);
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
