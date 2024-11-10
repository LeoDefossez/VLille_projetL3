package Vlille.vehicle.vehicleState.vehicleUnusableState;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import Vlille.MockCounterVehicleStateObserver;
import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.MockClassicalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.VehicleStateTest;

public class VehicleStolenStateTest extends VehicleStateTest {

	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleStolenState(v);
	}
	
	@Test
	public void testConstructorUsesReactTo() {
		MockCounterVehicleStateObserver obs = new MockCounterVehicleStateObserver();
		List<VehicleStateObserver> observers = new ArrayList<>();
		observers.add(obs);
		
		int count = obs.count_stolen;
		
		new VehicleStolenState(new MockClassicalVehicle(),observers);
		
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
