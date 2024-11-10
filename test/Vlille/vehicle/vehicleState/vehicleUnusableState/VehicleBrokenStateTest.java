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

class VehicleBrokenStateTest extends VehicleUnusableStateTest {

	@BeforeEach
	public void before() {
		super.before();
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleBrokenState(v) ;
	}
	
	@Test
	public void testConstructorUsesReactTo() {
		MockCounterVehicleStateObserver obs = new MockCounterVehicleStateObserver();
		List<VehicleStateObserver> observers = new ArrayList<>();
		observers.add(obs);
		
		int count = obs.count_broken;
		
		new VehicleBrokenState(new MockClassicalVehicle(),observers);
		
		assertEquals(count+1,obs.count_broken);
	}


	@Test
	public void testUpdateDurabilityChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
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
	public void testUpdateBatteryDoNotChangeStateWhenBatteryIsZero() {
		this.elecV.setBattery(0);
		VehicleState state = this.elecState;
		this.elecState.updateBattery();
		assertEquals(state, elecV.getVehicleState());
	}
	

}
