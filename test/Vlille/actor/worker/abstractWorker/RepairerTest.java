package Vlille.actor.worker.abstractWorker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.actor.worker.AbstractWorkerTest;
import Vlille.vehicle.bike.ElectricalBike;

class RepairerTest extends AbstractWorkerTest {

	@Override
	protected Actor createActor() {
		return new Repairer();
	}

	@Test
	public void testActOnVehicleAddDurabilityForAConcreteVehicle() {
		Vehicle v = new ElectricalBike();
		int dura = 0;
		v.setDurability(dura);
		
		this.actor.actOnVehicle(v);
		
		assertNotEquals(dura, v.getDurability());
	}

	
}
