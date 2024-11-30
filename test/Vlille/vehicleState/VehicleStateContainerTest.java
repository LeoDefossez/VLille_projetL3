package Vlille.vehicleState;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public abstract class VehicleStateContainerTest {
	
	protected VehicleStateContainer container;
	
	 @BeforeEach
	 public void before() {
		 this.container = this.createContainer();
	 }

	protected abstract VehicleStateContainer createContainer() ;
	
	@Test
	public void testEmptyContainerAreUsables() {
		assertTrue(this.container.isUsable());
	}
	
	@Test
	public void testContainerIsUnusableWithAnUnusableStateContained() {
		this.container.addState(new MockUnusableVehicleState());
		assertFalse(this.container.isUsable());
	}
	
	@Test
	public void testAddObserverAddThemToStatesContained() {
		MockUnusableVehicleState state = new MockUnusableVehicleState();
		this.container.addState(state);
		
		int count = state.count_AddObserver;
		
		this.container.addObserver(null);
		
		assertEquals(count +1 , state.count_AddObserver);
	}
	
	@Test
	public void testRemoveStateThowsExceptionWhenStateIsNotContained() {
		assertThrows(IllegalStateException.class , () -> this.container.removeState(new MockUnusableVehicleState()));
	}
	
	@Test
	public void testRemoveStateReallyRemoveTheState() {
		MockUnusableVehicleState state = new MockUnusableVehicleState();
		this.container.addState(state);
		
		//verification
		assertTrue(this.container.containState(state));
		
		this.container.removeState(state);
		
		assertFalse(this.container.containState(state));
	}
	
	@Test
	public void testUse_usesUseOfContainedStates() {
		MockUnusableVehicleState state = new MockUnusableVehicleState();
		this.container.addState(state);
		
		int count = state.count_use; 
		
		this.container.use(1);
		
		assertEquals(count +1 , state.count_use);
	}
	
	@Test
	public void testAddStateUseReactToAddMethod() {
		MockUnusableVehicleState state = new MockUnusableVehicleState();
		
		int count = state.count_reactTo; 
		
		this.container.addState(state);
		
		assertEquals(count +1 , state.count_reactTo);
	}
	
}