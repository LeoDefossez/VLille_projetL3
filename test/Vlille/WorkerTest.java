package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.vehicle.VehicleState;

public abstract class WorkerTest {
	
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


class mockCounterVehicle implements Vehicle{
	
	public int count_accept;
	
	public mockCounterVehicle(){
		count_accept = 0;
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		
	}

	@Override
	public int acceptWorker(Worker worker) {
		count_accept++;
		return 0;
	}

	@Override
	public VehicleState getVehicleState() {
		return null;
	}

	@Override
	public String vehicleSpecificity() {
		return null;
	}

	@Override
	public int getDurability() {
		return 0;
	}

	@Override
	public void setDurability(int durability) {
	}

	@Override
	public int getMaxDurability() {
		return 0;
	}

	@Override
	public void setVehicleState(VehicleState s) throws IllegalArgumentException {
		// Nothing
	}
	
	@Override
	public boolean isDecoration(Vehicle vehicle) {
		return this == vehicle;
	}
	
}

