package Vlille.vehicleState;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import Vlille.VehicleStatesTest;
import Vlille.vehicle.MockElectricalVehicle;

public abstract class VehicleStateContainerTest extends VehicleStatesTest{
	
	protected VehicleStateContainer container;
	
	@BeforeEach
	public void before() {
		 this.container = (VehicleStateContainer) this.createVehicleState();
	}

	
	@Test
	public void testEmptyContainerAreUsables() {
		assertTrue(this.container.isUsable());
	}
	
	@Test
	public void testContainerIsUnusableWithAnUnusableStateContained() {
		this.container.addState(new MockCounterVehicleState(this.container.getVehicle()));
		assertFalse(this.container.isUsable());
	}
	
	@Test
	public void testAddObserverAddThemToStatesContained() {
		MockCounterVehicleState state = new MockCounterVehicleState(this.container.getVehicle());
		this.container.addState(state);
		
		int count = state.count_AddObserver;
		
		this.container.addObserver(null);
		
		assertEquals(count +1 , state.count_AddObserver);
	}
	
	@Test
	public void testRemoveStateReallyRemoveTheState() {
		MockCounterVehicleState state = new MockCounterVehicleState(this.container.getVehicle());
		this.container.addState(state);
		
		//verification
		assertTrue(this.container.containState(state));
		
		this.container.removeState(state);
		
		assertFalse(this.container.containState(state));
	}
	
	@Test
	public void testUse_usesUseOfContainedStates() {
		MockCounterVehicleState state = new MockCounterVehicleState(this.container.getVehicle());
		this.container.addState(state);
		
		int count = state.count_use; 
		
		this.container.use(1);
		
		assertEquals(count +1 , state.count_use);
	}
	
	@Test
	public void testAddStateUseReactToAddMethod() {
		MockCounterVehicleState state = new MockCounterVehicleState(this.container.getVehicle());
		
		int count = state.count_reactTo; 
		
		this.container.addState(state);
		
		assertEquals(count +1 , state.count_reactTo);
	}
	
	@Test
	public void testAddStateThrowsExceptionIfNewStateIsNotForTheVehicle() {
		MockCounterVehicleState state = new MockCounterVehicleState(new MockElectricalVehicle());
		
		assertThrows(IllegalArgumentException.class, () -> this.container.addState(state));
	}
	
}