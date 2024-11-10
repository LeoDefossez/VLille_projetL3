package Vlille.vehicle.vehicleState.vehicleUsableState;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

import Vlille.MockCounterVehicleStateObserver;
import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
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
		this.elecV.setVehicleState(this.elecState);
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleNormalState(v) ;
	}


	@Test
	public void testUpdateDurabilityDoNotChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
		VehicleState state = this.elecState;
		this.elecState.updateDurability();
		assertEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateDurabilityChangeStateWhenDurabilityIsZero() {
		this.elecV.setDurability(0);
		VehicleState state = this.elecState;
		this.elecState.updateDurability();
		assertNotEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void TestUpdateDurabilityConserveObserversWhenChangingTheState(){
		this.elecState.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.elecState.getObservers();
		this.elecV.setDurability(0);
		this.elecState.updateDurability();
		
		assertEquals(this.elecV.getVehicleState().getObservers(), obs);
	}
	
	@Test
	public void testUpdateBatteryDoNotChangeStateWhenBatteryIsNotZero() {
		this.elecV.setBattery(1);
		VehicleState state = this.elecState;
		this.elecState.updateBattery();
		assertEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateBatteryChangeStateWhenBatteryIsZero() {
		this.elecV.setBattery(0);
		VehicleState state = this.elecState;
		this.elecState.updateBattery();
		assertNotEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void TestUpdateBatteryConserveObserversWhenChangingTheState(){
		this.elecState.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.elecState.getObservers();
		this.elecV.setBattery(0);
		this.elecState.updateBattery();
		
		assertEquals(this.elecV.getVehicleState().getObservers(), obs);
	}
	
}
