package Vlille.vehicle.bike;

import static org.junit.Assert.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.vehicleState.vehicleUsableState.MockCounterVehicleState;

public class ElectricalBikeTest extends BikeFrameTest {
	
	protected ElectricalVehicle electricVehicle;
	
	@BeforeEach
	public void before() {
		super.before();
		this.electricVehicle = new ElectricalBike();
	}
	
	@Override
	public Vehicle createUsableVehicle() {
		return new ElectricalBike();
	}
	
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
		Boolean b = new ElectricalBike().getMaxBattery() > 0;
		assertTrue(b);
	}
	
	@Test
	public void testUseReduceTheBatteryIfUsable() {
		assertTrue(this.electricVehicle.isUsable());
		int battery = this.electricVehicle.getBattery();
		this.electricVehicle.use(1);
		assertNotEquals(battery, this.electricVehicle.getBattery());
	}
	
	@Test
	public void testUseDoesNotReduceTheBatteryIfUnUsable() {
		this.electricVehicle.setBattery(0);
		assertFalse(this.electricVehicle.isUsable());
		
		int battery = this.electricVehicle.getBattery();
		try {
			this.electricVehicle.use(1);
		}catch(IllegalStateException e) {}
		
		assertEquals(battery, this.electricVehicle.getBattery());
	}
	
	@Test
	public void testSetBatteryUsesUpdateBatteryFromState() {
		MockCounterVehicleState s = new MockCounterVehicleState(this.electricVehicle);
		this.electricVehicle.setVehicleState(s);
		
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

