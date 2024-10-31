package Vlille.worker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.Worker;
import Vlille.WorkerTest;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.vehicleEmplacement.AbstractEmplacement;
import Vlille.worker.abstractWorker.Emplacement_Worker_adapter;

public class Emplacement_Worker_adapterTest extends WorkerTest {
	
	private MockCounterVehicleEmplacement emplacement;
	
	@BeforeEach
	public void before() {
		super.before();
		this.emplacement = new MockCounterVehicleEmplacement();
	}


	@Override
	protected Worker createWorker() {
		// TODO Auto-generated method stub
		return new Emplacement_Worker_adapter(this.emplacement);
	}

	@Test
	public void testActOnVehicleWithConcreteClassUseTheExpectedMethods() {
		int count_sup = this.emplacement.count_actOnVehicle_superclass;
		int count_sub = this.emplacement.count_actOnVehicle_subclasses;
		Vehicle v = new MockElectricalVehicle();
		
		this.emplacement.setVehicle(v);
		
		assertEquals(count_sup +1, this.emplacement.count_actOnVehicle_superclass);
		assertEquals(count_sub +1, this.emplacement.count_actOnVehicle_subclasses);
	}
}

class MockCounterVehicleEmplacement extends AbstractEmplacement {
	
	public int count_actOnVehicle_superclass;
	public int count_actOnVehicle_subclasses;
	private Vehicle v;
	
	public MockCounterVehicleEmplacement() {
		super();
		count_actOnVehicle_superclass = 0;
		count_actOnVehicle_subclasses = 0;
		v = null;
	}
	
	@Override
	public int actOnVehicle(Vehicle v) {
		count_actOnVehicle_superclass++;
		return 0;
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

	@Override
	public void setVehicle(Vehicle v) throws IllegalStateException {
		this.v = v;
	}

	@Override
	public Vehicle removeVehicle() throws IllegalStateException {
		Vehicle res = this.v;
		this.v = null;
		return res;
	}

	@Override
	public Vehicle getVehicle() {
		return this.v;
	}

	@Override
	public Boolean isUsed() {
		return !( v == null);
	}
	
}
