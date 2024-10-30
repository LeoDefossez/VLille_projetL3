package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public abstract class VehicleTest {
	
	protected Vehicle vehicle;
	
	@BeforeEach
	public void before() {
		this.vehicle = this.createUsableVehicle();
	}
	
	
	public abstract Vehicle createUsableVehicle();
	
	@Test
	public void testIsUsableWhenDurabilityIsZero(){
		this.vehicle.setDurability(0);
		assertFalse(this.vehicle.isUsable());
	}
	
	@Test
	public void testIsUsableWhenDurabilityIsNotZero(){
		this.vehicle.setDurability(1);
		assertTrue(this.vehicle.isUsable());
	}
	
	@Test
	public void testUseReduceDurabilityifUsable() {
		assertTrue(this.vehicle.isUsable());
		int durability = this.vehicle.getDurability();
		this.vehicle.use(1);
		assertNotEquals(durability,this.vehicle.getDurability());
	}
	
	@Test
	public void testUseReduceDurabilityifUnUsable() {
		this.vehicle.setDurability(0);
		assertFalse(this.vehicle.isUsable());
		
		int durability = this.vehicle.getDurability();
		this.vehicle.use(1);
		assertEquals(durability,this.vehicle.getDurability());
	}
	
	@Test
	public void testUseThrowExceptionWhenIllegalPeriod_IsZero() {
		assertThrows(IllegalArgumentException.class, () -> this.vehicle.use(0));
	}
	
	@Test
	public void testUseThrowExceptionWhenIllegalPeriod_IsNegative() {
		assertThrows(IllegalArgumentException.class, () -> this.vehicle.use(-1));
	}
	
	@Test
	public void testUseThrowExceptionWhenVehicleIsUnUsable() {
		//setting unusable and verifying it is unusable
		this.vehicle.setDurability(0);
		assertFalse(this.vehicle.isUsable());
		//verifying the throws
		assertThrows(IllegalStateException.class, () -> this.vehicle.use(1));
	}
	
	@Test
	public void testMaxDurabilityShouldBeStricltyPositive() {
		Boolean b = this.vehicle.getMaxDurability() > 0;
		assertTrue(b);
	}
	
	
	@Test 
	public void testAcceptUsesActOnVehicleForSubClasses() {
		mockWorkerCounter mock = new mockWorkerCounter();
		int count_vehicle = mock.get_count_vehicle();
		int count_subclasses = mock.get_count_subClasses();
		
		this.vehicle.accept(mock);
		assertEquals(count_vehicle, mock.get_count_vehicle());
		assertEquals(count_subclasses +1 , mock.get_count_subClasses());
	}
	
	@Test
	public void testSetDurabilityUsesUpdateDurabilityFromState() {
		Vehicle v = new MockElectricalVehicle();
		MockCounterVehicleState s = new MockCounterVehicleState(v);
		
		int count = s.count_updateDurability;
		v.setDurability(2);
		assertEquals(count+1, s.count_updateDurability);
	}
	
	@Test
	public void testSetBatteryUsesUpdateBatteryFromState() {
		MockElectricalVehicle v = new MockElectricalVehicle();
		MockCounterVehicleState s = new MockCounterVehicleState(v);
		
		int count = s.count_updateBattery;
		v.setBattery(2);
		assertEquals(count+1, s.count_updateBattery);
	}
}


class mockWorkerCounter implements Worker {
	
	private int count_vehicle;
	private int count_subClasses;
	
	
	public mockWorkerCounter() {
		this.set_count_to_zero();
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		this.count_vehicle++;
		return 0;
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		this.count_subClasses++;
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		this.count_subClasses++;
		return 0;
	}
	
	public int get_count_vehicle() {
		return this.count_vehicle;
	}
	
	public int get_count_subClasses() {
		return this.count_subClasses;
	}
	
	public void set_count_to_zero() {
		this.count_vehicle = 0;
		this.count_subClasses = 0;
	}

}


class MockCounterVehicleState extends VehicleState{

	public int count_updateDurability;
	public int count_updateBattery;
	
	protected MockCounterVehicleState(Vehicle vehicle) {
		super(vehicle);
		this.set_count_to_zero();
	}

	private void set_count_to_zero() {
		this.count_updateBattery = 0;
		this.count_updateDurability = 0;
	}

	@Override
	public boolean isUsable() {
		return true;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		//Nothing
	}

	@Override
	public void updateDurability() {
		this.count_updateDurability++;
		
	}

	@Override
	public void updateBattery() throws IllegalStateException {
		this.count_updateBattery++;
		
	}
	
}