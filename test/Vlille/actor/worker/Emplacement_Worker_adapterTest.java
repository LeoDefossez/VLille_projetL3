package Vlille.actor.worker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.actor.Worker;
import Vlille.actor.WorkerTest;
import Vlille.actor.vehicleEmplacement.AbstractEmplacement;
import Vlille.actor.worker.abstractWorker.Emplacement_Worker_adapter;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;

public class Emplacement_Worker_adapterTest extends WorkerTest {
	
	private MockCounterVehicleEmplacement emplacement;
	
	@BeforeEach
	public void before() {
		super.before();
		this.emplacement = new MockCounterVehicleEmplacement();
	}


	@Override
	protected Worker createWorker() {
		return new Emplacement_Worker_adapter(this.emplacement);
	}

	@Test
	public void testActOnVehicleWithConcreteClassUseTheExpectedMethods() {
		int count_sup = this.emplacement.count_actOnVehicle_superclass;
		int count_sub = this.emplacement.count_actOnVehicle_subclasses;
		Vehicle v = new MockElectricalBike();
		
		this.emplacement.setVehicle(v);
		
		this.emplacement.actOnVehicle(v);
		assertEquals(count_sup +1, this.emplacement.count_actOnVehicle_superclass);
		assertEquals(count_sub +1, this.emplacement.count_actOnVehicle_subclasses);
	}
}

class MockCounterVehicleEmplacement extends AbstractEmplacement {
	
	public int count_actOnVehicle_superclass;
	public int count_actOnVehicle_subclasses;
	
	public MockCounterVehicleEmplacement() {
		super();
		count_actOnVehicle_superclass = 0;
		count_actOnVehicle_subclasses = 0;
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		count_actOnVehicle_superclass++;
		return super.actOnVehicle(v);
	}

	@Override
	public int actOnVehicle(ElectricalBike v) {
		count_actOnVehicle_subclasses++;
		return 0;
	}

	@Override
	public int actOnVehicle(ClassicalBike v) {
		count_actOnVehicle_subclasses++;
		return 0;
	}
}


class MockElectricalBike extends ElectricalBike {
	
	public MockElectricalBike() {
	}

	@Override
	public int acceptWorker(Worker worker) {
		return worker.actOnVehicle(this);
	}
}

