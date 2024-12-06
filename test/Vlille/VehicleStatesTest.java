package Vlille;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.vehicleState.MockCounterVehicleState;

public abstract class VehicleStatesTest {

	protected VehicleState state;

	@BeforeEach
	public void before() {
		this.state = this.createVehicleState();
	}

	protected abstract VehicleState createVehicleState();
	
	@Test
	public void testTwoInstanceOfTheSameTypeAreEquals() {
		assertTrue(this.createVehicleState().equals(this.createVehicleState()));
	}
	
	@Test
	public void testTwoInstanceOfDifferentTypeAreNotEquals() {
		assertFalse(this.createVehicleState().equals(new MockCounterVehicleState(null)));
	}
}
