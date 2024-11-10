package Vlille.actor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Actor;
import Vlille.Vehicle;
import Vlille.vehicle.mockCounterVehicle;

public abstract class WorkerTest{
	
	protected Worker worker;
	
	@BeforeEach
	public void before() {
		this.worker = createWorker();
	}
	
	protected abstract Worker createWorker();

	@Test
	public void testActOnVehicleForAllVehicleUseAccept() {
		mockCounterVehicle v = new mockCounterVehicle();
		int count = v.count_accept;
		
		this.worker.actOnVehicle((Vehicle) v);
		assertEquals(count +1 , v.count_accept);
	}

}
