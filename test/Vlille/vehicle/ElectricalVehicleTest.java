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
	public void testMaxBatteryShouldBeStricltyPositive() {
		Boolean b = this.electricVehicle.getMaxBattery() > 0;
		assertTrue(b);
	}
}
