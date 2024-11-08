package Vlille.actor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.ActorTest;
import Vlille.vehicle.mockCounterVehicle;

public abstract class VehicleEmplacementTest extends ActorTest{
	
	protected VehicleEmplacement emplacement;
	
	@BeforeEach
	public void before() {
		super.before();
		this.emplacement = (VehicleEmplacement) createActor();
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
