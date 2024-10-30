package Vlille.vehicle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.VehicleTest;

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
}
