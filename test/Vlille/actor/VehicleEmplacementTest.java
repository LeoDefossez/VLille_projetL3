package Vlille.actor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.vehicle.mockCounterVehicle;

public abstract class VehicleEmplacementTest{
	
	protected VehicleEmplacement emplacement;
	
	@BeforeEach
	public void before() {
		this.emplacement = createEmplacement();
	}
	
	protected abstract VehicleEmplacement createEmplacement();
	
	
	@Test
	public void testActOnVehicleWithoutArgumentUseAcceptWhenAVehicleIsStored() {
		mockCounterVehicle v = new mockCounterVehicle();
		int count = v.count_accept;
		this.emplacement.setVehicle(v);
		
		this.emplacement.actOnVehicle();
		assertEquals(count +1 , v.count_accept);
	}
	
	@Test
	public void testActOnVehicleWithoutDontThrowExceptionIfNoVehicleIsStored() {
		try {
			assertNull(this.emplacement.getVehicle());
			this.emplacement.actOnVehicle();
		}catch (IllegalArgumentException e){
			fail();
		}
	}
	
	@Test
	public void testActOnVehicleForAllVehicleUseAccept() {
		mockCounterVehicle v = new mockCounterVehicle();
		int count = v.count_accept;
		this.emplacement.setVehicle(v);
		
		this.emplacement.actOnVehicle((Vehicle) v);
		assertEquals(count +1 , v.count_accept);
	}
	
	@Test
	public void testActOnVehicleThrowExceptionWhenNotOnTheEmplacament() {
		mockCounterVehicle v = new mockCounterVehicle();
		assertThrows(IllegalArgumentException.class, () ->  this.emplacement.actOnVehicle((Vehicle) v));
	}
	
	@Test
	public void testIsUsed() {
		try {
			this.emplacement.removeVehicle();
		}catch(IllegalStateException e) {}
		
		assertFalse(this.emplacement.isUsed());
		this.emplacement.setVehicle(new mockCounterVehicle());
		assertTrue(this.emplacement.isUsed());
		this.emplacement.removeVehicle();
		assertFalse(this.emplacement.isUsed());
	}
	
	@Test
	public void testSetVehicleThrowsExceptionWhenAlreadyOccupied() {
		try {
			this.emplacement.removeVehicle();
		}catch(IllegalStateException e) {}
		
		this.emplacement.setVehicle(new mockCounterVehicle());
		assertThrows(IllegalStateException.class, () -> this.emplacement.setVehicle(new mockCounterVehicle()));
	}
	
	@Test
	public void testRemoveVehicleThrowsExceptionWhenNotOccupied() {
		try {
			this.emplacement.removeVehicle();
		}catch(IllegalStateException e) {}
		
		assertThrows(IllegalStateException.class, () -> this.emplacement.removeVehicle());
	}
}
