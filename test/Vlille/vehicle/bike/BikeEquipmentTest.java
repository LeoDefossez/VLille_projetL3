package Vlille.vehicle.bike;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.Worker;
import Vlille.vehicle.Bike;
import Vlille.vehicle.BikeTest;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.vehicleState.vehicleUsableState.VehicleNormalState;
import Vlille.worker.MockWorkerCounter;

public abstract class BikeEquipmentTest extends BikeTest {

	@Override
	public Vehicle createUsableVehicle() {
		return createEquipment(new MockBikeCounter());
	}

	public abstract Bike createEquipment(Bike v);
	
	@Test
	public void testIsUsableCountOfBikeOne(){
		int count = MockBikeCounter.count_isUsable;
		this.vehicle.isUsable();
		assertEquals(count +1 ,MockBikeCounter.count_isUsable);
 	}
	
	@Test
	public void testUseCountOfBikeOne(){
		int count = MockBikeCounter.count_use;
		this.vehicle.use(1);
		assertEquals(count +1 ,MockBikeCounter.count_use);
	}
	
	@Test
	public void testAcceptCountOfBikeOne(){
		int count = MockBikeCounter.count_accept;
		this.vehicle.acceptWorker(new MockWorkerCounter());
		assertEquals(count +1 ,MockBikeCounter.count_accept);
	}
	
	@Test
	public void testGetVehicleStateCountOfBikeOne(){
		int count = MockBikeCounter.count_getVehicleState;
		this.vehicle.getVehicleState();
		assertEquals(count +1 ,MockBikeCounter.count_getVehicleState);
	}
	
	@Test
	public void testVehicleSpecificityCountOfBikeOne(){
		int count = MockBikeCounter.count_vehicleSpecificity;
		this.vehicle.vehicleSpecificity();
		assertEquals(count +1 ,MockBikeCounter.count_vehicleSpecificity);
	}
	
	@Test
	public void testGetDurabilityCountOfBikeOne(){
		int count = MockBikeCounter.count_getDurability;
		this.vehicle.getDurability();
		assertEquals(count +1 ,MockBikeCounter.count_getDurability);
	}
	
	@Test
	public void testSetDurabilityCountOfBikeOne(){
		int count = MockBikeCounter.count_setDurability;
		this.vehicle.setDurability(1);
		assertEquals(count +1 ,MockBikeCounter.count_setDurability);
	}
	
	@Test
	public void testGetMaxDurabilityCountOfBikeOne(){
		int count = MockBikeCounter.count_getMaxDurability;
		this.vehicle.getMaxDurability();
		assertEquals(count +1 ,MockBikeCounter.count_getMaxDurability);
	}

}


class MockBikeCounter extends ElectricalBike{
	
	public static int count_isUsable;
	public static int count_use;
	public static int count_accept;
	public static int count_getVehicleState;
	public static int count_vehicleSpecificity;
	public static int count_getDurability;
	public static int count_setDurability;
	public static int count_getMaxDurability;
	
	
	public MockBikeCounter() {
		super();
		this.set_count_to_zero();
	}
	
	private void set_count_to_zero() {
		count_isUsable = 0;
		count_use = 0;
		count_accept = 0;
		count_getVehicleState = 0;
		count_vehicleSpecificity = 0;
		count_getDurability = 0;
		count_setDurability = 0;
		count_getMaxDurability = 0;
	}

	@Override
	public boolean isUsable() {
		count_isUsable++;
		return super.isUsable();
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		count_use++;
		super.use(nbPeriod);
	}

	@Override
	public int acceptWorker(Worker worker) {
		count_accept++;
		super.acceptWorker(worker);
		return 0;
	}

	@Override
	public VehicleState getVehicleState() {
		count_getVehicleState++;
		return super.getVehicleState();
	}

	@Override
	public String vehicleSpecificity() {
		count_vehicleSpecificity++;
		return super.vehicleSpecificity();
	}

	@Override
	public int getDurability() {
		count_getDurability++;
		return super.getDurability();
	}

	@Override
	public void setDurability(int durability) {
		count_setDurability++;
		super.setDurability(durability);
	}

	@Override
	public int getMaxDurability() {
		count_getMaxDurability++;
		return super.getMaxDurability();
	}

	@Override
	public void setVehicleState(VehicleState s) throws IllegalArgumentException {
		super.setVehicleState(s);
	}
	
}
