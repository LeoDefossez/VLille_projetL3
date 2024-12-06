package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.abstractEmplacement.MockCounterEmplacement;
import Vlille.vehicle.MockClassicalVehicle;

public abstract class RedistributionMethodTest {
	
	RedistributionMethod method;
	
	@BeforeEach
	public void before() {
		this.method = this.createMethod();
	}

	protected abstract RedistributionMethod createMethod();
	
	protected MockRentalStation createMockRentalStation(String id, int toAdd) {
		VehicleEmplacement[] slots = new VehicleEmplacement[toAdd];
		for (int i = 0; i < toAdd ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		return new MockRentalStation("", toAdd, slots);
	}
	
	@Test
	public void testInsertVehicleThrowsExceptionWhenAllGivenRentalStationAreFull() {
		int toAdd = 12;
		RentalStation s = this.createMockRentalStation("", toAdd);
		for (int i = 0; i < toAdd ; i++) {
			s.addVehicle(new MockClassicalVehicle());
		}
		List<RentalStation> l = new ArrayList<>();
		l.add(s);
		assertThrows(IllegalArgumentException.class , () -> this.method.insertVehicle(new MockClassicalVehicle(), l));
	}
	
}
