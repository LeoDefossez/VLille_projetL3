package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
}
