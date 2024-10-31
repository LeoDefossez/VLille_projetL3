package Vlille.vehicle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.VehicleTest;
import Vlille.vehicle.vehicleState.vehicleUsableState.MockCounterVehicleState;

public abstract class ElectricalVehicleTest extends VehicleTest {
	
	protected ElectricalVehicle electricVehicle;
	
	@BeforeEach
	public void before() {
		super.before();
		this.electricVehicle = createElectricalVehicle();
	}
	
	protected abstract ElectricalVehicle createElectricalVehicle();
	
	@Test
	public void testIsUsableWhenBatteryIsZero(){
		this.electricVehicle.setBattery(0);
		assertFalse(this.electricVehicle.isUsable());
	}
	
	@Test
	public void testIsUsableWhenBatteryIsNotZero(){
		this.electricVehicle.setBattery(1);
		assertTrue(this.vehicle.isUsable());
	}
	
	@Test
	public void testMaxBatteryShouldBeStricltyPositive() {
		Boolean b = this.electricVehicle.getMaxBattery() > 0;
		assertTrue(b);
	}
	
	@Test
	public void testSetBatteryUsesUpdateBatteryFromState() {
		MockCounterVehicleState s = new MockCounterVehicleState(this.electricVehicle);
		this.electricVehicle.setVehicleState(new MockCounterVehicleState(this.electricVehicle));
		
		int count = s.count_updateBattery;
		this.electricVehicle.setBattery(2);
		assertEquals(count+1, s.count_updateBattery);
	}
	
	@Test
	public void testSetBatteryIsMinimumZero() {
		this.electricVehicle.setBattery(-1);
		assertEquals(this.electricVehicle.getBattery(), 0);
	}
}
