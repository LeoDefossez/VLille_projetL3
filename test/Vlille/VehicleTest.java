package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.actor.worker.MockWorkerCounter;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.vehicleState.vehicleUsableState.MockCounterVehicleState;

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
		try {
			this.vehicle.use(1);
		}catch(IllegalStateException e) {}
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
		MockWorkerCounter mock = new MockWorkerCounter();
		int count_vehicle = mock.get_count_vehicle();
		int count_subclasses = mock.get_count_subClasses();
		
		this.vehicle.acceptWorker(mock);
		assertEquals(count_vehicle, mock.get_count_vehicle());
		assertEquals(count_subclasses +1 , mock.get_count_subClasses());
	}
	
	@Test
	public void testSetVehicleThrowExceptionWhenNotTheSameTypeOfVehicle(){
		MockElectricalVehicle v = new MockElectricalVehicle();
		MockCounterVehicleState s = new MockCounterVehicleState(v);
		
		assertThrows(IllegalArgumentException.class, () ->this.vehicle.setVehicleState(s));
	}
	
	@Test
	public void testSetVehicleThrowExceptionWhenNotTheSameVehicleButSameType(){
		Vehicle v = createUsableVehicle();
		MockCounterVehicleState s = new MockCounterVehicleState(v);
		
		assertThrows(IllegalArgumentException.class, () ->this.vehicle.setVehicleState(s));
	}
	
	
	@Test
	public void testSetDurabilityUsesUpdateDurabilityFromState() {
		MockCounterVehicleState s = new MockCounterVehicleState(this.vehicle);
		this.vehicle.setVehicleState(s);
		
		int count = s.get_count_updateDurability();
		this.vehicle.setDurability(2);
		assertEquals(count+1, s.get_count_updateDurability());
	}
	
	@Test
	public void testSetDurbilityIsMinimumZero() {
		this.vehicle.setDurability(-1);
		assertEquals(this.vehicle.getDurability(), 0);
	}
	
}


