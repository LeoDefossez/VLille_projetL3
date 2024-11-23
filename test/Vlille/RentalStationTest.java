package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.abstractEmplacement.MockCounterEmplacement;
import Vlille.exceptions.FullStationException;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.mockCounterVehicle;

public abstract class RentalStationTest {

	protected RentalStation station;
	
	@BeforeEach
	public void before() {
		this.station = CreateRentalStation();
	}
	
	protected abstract RentalStation CreateRentalStation();

	@Test
	public void testConstructorThrowsExceptionWhenCapacityBelow10() {
		int capacity = 9;
		VehicleEmplacement[] slots = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		assertThrows(IllegalArgumentException.class, () -> new MockRentalStation("", capacity, slots));
	}
	
	@Test
	public void testConstructorThrowsExceptionWhenCapacityAbove20() {
		int capacity = 21;
		VehicleEmplacement[] slots = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		assertThrows(IllegalArgumentException.class, () -> new MockRentalStation("", capacity, slots));
	}
	
	@Test
	public void testConstructorThrowsExceptionWhenOneEmplacementIsNull() {
		int capacity = 15;
		VehicleEmplacement[] slots = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity - 1 ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		assertThrows(IllegalArgumentException.class, () -> new MockRentalStation("", capacity, slots));
	}
	
	@Test
	public void testConstructorThrowsExceptionWhenCapacityDontMatchTheNumberOfEmplacements() {
		int capacity = 15;
		VehicleEmplacement[] slots = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		assertThrows(IllegalArgumentException.class, () -> new MockRentalStation("", capacity -1, slots));
	}
	
	@Test
	public void testConstructorThrowsExceptionWhenAnEmplacementsIsNotEmpty() {
		int capacity = 15;
		VehicleEmplacement[] slots = new VehicleEmplacement[capacity];
		for (int i = 0; i < capacity ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		slots[0].setVehicle(new mockCounterVehicle());
		assertThrows(IllegalArgumentException.class, () -> new MockRentalStation("", capacity, slots));
	}
	
	 @Test
	 public void testApplyPeriodUseActOnVehicleOnAllEmplacements() {
		//variables
		int capacity = 15;
		MockCounterEmplacement[] slots = new MockCounterEmplacement[capacity];
		int counts = 0;
		int counts_after = 0;
		
		//Creation of station and taking the counts
		for (int i = 0; i < capacity ; i++) {
			slots[i] = new MockCounterEmplacement();
			counts += slots[i].count_actOn;
		}
		RentalStation station = new MockRentalStation("", capacity , slots);
		
		// verifying that the method apply period use ActOnVehicle for all emplacements
		station.applyPeriod();
		for(int i = 0; i < capacity ; i++) {
			counts_after += slots[i].count_actOn;
		}
		assertEquals(counts +  capacity, counts_after);
	 }
	 
	 @Test
	 public void testReturnVehicleThrowsExceptionWhenNoSlotsLefts() {
		int free_slots = this.station.numberFreeSlots();
		for (int i = 0; i < free_slots ; i++) {
			this.station.returnVehicle(new mockCounterVehicle());
		}
		
		assertThrows(FullStationException.class, () -> this.station.returnVehicle(new mockCounterVehicle()));
	 }
	 
	 @Test
	 public void testReturnVehicleUseReactToRentVehicle() {
		// Variables
		int free_slots = this.station.numberFreeSlots();
		assertNotEquals(free_slots,0);
		MockCounterStationObserver obs = new MockCounterStationObserver();
		int count = obs.count_add;
		
		//Test
		this.station.addObserver(obs);
		this.station.returnVehicle(new mockCounterVehicle());
		
		assertEquals(count+ 1,obs.count_add);
	 }
	 
	 @Test
	 public void testAddVehicleThrowsExceptionWhenNoSlotsLefts() {
		int free_slots = this.station.numberFreeSlots();
		for (int i = 0; i < free_slots ; i++) {
			this.station.addVehicle(new mockCounterVehicle());
		}
		
		assertThrows(FullStationException.class, () -> this.station.addVehicle(new mockCounterVehicle()));
	 }
	 
	 @Test
	 public void testAddVehicleDontUseReactToRentVehicle() {
		// Variables
		int free_slots = this.station.numberFreeSlots();
		assertNotEquals(free_slots,0);
		MockCounterStationObserver obs = new MockCounterStationObserver();
		int count = obs.count_add;
		
		//Test
		this.station.addObserver(obs);
		this.station.addVehicle(new mockCounterVehicle());
		
		assertEquals(count,obs.count_add);
	 }
	 
	 @Test
	 public void testAvailaibleVehicleDoesNotContainsVehicleUnusable() {
		 Vehicle v = new MockUnusableVehicle();
		 this.station.returnVehicle(v);
		 assertTrue(this.station.getVehicles().contains(v));
		 assertFalse(this.station.availableVehicles().contains(v));
	 }
	 
	 
	 @Test
	 public void testRentVehicleThrowsExceptionWhenVehicleIsNotInTheStation() {
		 //a new vehicle can't be in the station
		assertThrows(NoSuchElementException.class, () -> this.station.rentVehicle(new mockCounterVehicle()));
	 }
	 
	 @Test
	 public void testRentVehicleUseReactToRentVehicle() {
		// Variables
		int free_slots = this.station.numberFreeSlots();
		assertNotEquals(free_slots,0);
		MockCounterStationObserver obs = new MockCounterStationObserver();
		int count = obs.count_remove;
		Vehicle v = new mockCounterVehicle();
		
		//Test
		this.station.addObserver(obs);
		this.station.returnVehicle(v);
		this.station.rentVehicle(v);
		
		assertEquals(count+ 1,obs.count_remove);
	 }
	 
	 @Test
	 public void testRemoveVehicleThrowsExceptionWhenVehicleIsNotInTheStation() {
		 //a new vehicle can't be in the station
		assertThrows(NoSuchElementException.class, () -> this.station.removeVehicle(new mockCounterVehicle()));
	 }
	 
	 @Test
	 public void testRemoveVehicleDontUseReactToRemoveVehicle() {
		// Variables
		int free_slots = this.station.numberFreeSlots();
		assertNotEquals(free_slots,0);
		MockCounterStationObserver obs = new MockCounterStationObserver();
		int count = obs.count_remove;
		Vehicle v = new mockCounterVehicle();
		
		//Test
		this.station.addObserver(obs);
		this.station.returnVehicle(v);
		this.station.removeVehicle(v);
		
		assertEquals(count,obs.count_remove);
	 }
	 
	 @Test
	 public void testNumberFreeSlotsShouldBeEqualToCapacityOnCreation() {
		RentalStation station = this.CreateRentalStation();
		assertEquals( station.numberFreeSlots(), station.getCapacity());
	 }
	 
	 @Test
	 public void testNumberUsedSlotsShouldBeZeroCreation() {
		RentalStation station = this.CreateRentalStation();
		assertEquals(station.numberUsedSlots(), 0);
	 }
	 
}

class MockUnusableVehicle implements Vehicle{
	
	public MockUnusableVehicle() {
		//Nothing
	}
	
	@Override
	public boolean isUsable() {
		return false;
	}

	@Override
	public void use(int nbPeriod) throws IllegalArgumentException, IllegalStateException {
		//Nothing
	}

	@Override
	public int acceptActor(Actor actor) {
		//Nothing
		return 0;
	}

	@Override
	public VehicleState getVehicleState() {
		//Nothing
		return null;
	}

	@Override
	public void setVehicleState(VehicleState s) throws IllegalArgumentException {
		//Nothing
	}

	@Override
	public String vehicleSpecificity() {
		//Nothing
		return null;
	}

	@Override
	public int getDurability() {
		//Nothing
		return 0;
	}

	@Override
	public void setDurability(int durability) {
		//Nothing
		
	}

	@Override
	public int getMaxDurability() {
		//Nothing
		return 0;
	}

	@Override
	public int getId() {
		return 0;
	}
	
}
