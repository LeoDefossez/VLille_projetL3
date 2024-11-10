package Vlille.vehicle.vehicleState.vehicleUnusableState;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.MockCounterVehicleStateObserver;
import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.MockClassicalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.vehicleState.VehicleUnusableStateTest;

class VehicleDischargedStateTest extends VehicleUnusableStateTest {

	@BeforeEach
	public void before() {
		super.before();
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleDischargedState(v) ;
	}
	
	@Test
	public void testConstructorUsesReactTo() {
		MockCounterVehicleStateObserver obs = new MockCounterVehicleStateObserver();
		List<VehicleStateObserver> observers = new ArrayList<>();
		observers.add(obs);
		
		int count = obs.count_discharged;
		
		new VehicleDischargedState(new MockClassicalVehicle(),observers);
		
		assertEquals(count+1,obs.count_broken);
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
