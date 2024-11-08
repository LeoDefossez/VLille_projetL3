package Vlille.actor.worker.abstractWorker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.actor.Worker;
import Vlille.actor.worker.AbstractWorkerTest;
import Vlille.actor.worker.abstractWorker.Repairer;
import Vlille.vehicle.bike.ElectricalBike;

class RepairerTest extends AbstractWorkerTest {

	@Override
	protected Worker createWorker() {
		return new Repairer();
	}

	@Test
	public void testActOnVehicleAddDurabilityForAConcreteVehicle() {
		Vehicle v = new ElectricalBike();
		int dura = 0;
		v.setDurability(dura);
		
		this.worker.actOnVehicle(v);
		
		assertNotEquals(dura, v.getDurability());
	}
}
