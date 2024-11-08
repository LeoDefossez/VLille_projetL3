package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.actor.Worker;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.mockCounterVehicle;

public abstract class ActorTest {
	
	protected Actor actor;
	
	@BeforeEach
	public void before() {
		this.actor = createActor();
	}
	
	protected abstract Actor createActor();

	@Test
	public void testActOnVehicleForAllVehicleUseAccept() {
		mockCounterVehicle v = new mockCounterVehicle();
		int count = v.count_accept;
		
		this.actor.actOnVehicle((Vehicle) v);
		assertEquals(count +1 , v.count_accept);
	}

}


