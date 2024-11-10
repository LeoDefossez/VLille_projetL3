package Vlille.vehicle.vehicleState.vehicleUnusableState;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.MockCounterVehicleStateObserver;
import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.vehicleState.VehicleUnusableStateTest;

class VehicleDischargedStateTest extends VehicleUnusableStateTest {
	private ElectricalVehicle elecV;
	private VehicleState elecState;
	
	@BeforeEach
	public void before() {
		super.before();
		this.elecV = new MockElectricalVehicle();
		this.elecState = new VehicleDischargedState(this.elecV);
		this.elecV.setVehicleState(this.elecState);
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleDischargedState(v) ;
	}
	
	
	@Test
	public void testUpdateDurabilityDoNotChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
		VehicleState state = this.elecState;
		this.elecState.updateDurability();
		assertEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateDurabilityDoNotChangeStateWhenDurabilityIsZero() {
		this.elecV.setDurability(0);
		VehicleState state = this.elecState;
		this.elecState.updateDurability();
		assertEquals(state, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateBatteryChangeStateWhenBatteryIsNotZero() {
		this.elecV.setBattery(1);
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
