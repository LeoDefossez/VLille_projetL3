package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.abstractEmplacement.MockCounterEmplacement;
import Vlille.exceptions.FullCenterException;
import Vlille.rentalStation.RentalStationALLInOne;
import Vlille.vehicle.mockCounterVehicle;
import Vlille.vehicle.vehicleState.vehicleUnusableState.VehicleStolenState;

public abstract class ControlCenterTest {
	
	protected ControlCenter center;
	
	@BeforeEach
	public void before() {
		this.center = this.createControlCenter();
	}
	
	protected abstract ControlCenter createControlCenter();
	
	protected MockRentalStation createMockRentalStation(String id, int toAdd) {
		VehicleEmplacement[] slots = new VehicleEmplacement[toAdd];
		for (int i = 0; i < toAdd ; i++) {
			slots[i] = new MockCounterEmplacement();
		}
		return new MockRentalStation("", toAdd, slots);
	}
	
	@Test
	public void testAddVehicleThrowExceptionWhenNoStorageLeft() {
		//Making sure the 
		int capacityLeft = this.center.getLeftVehicleCapacity();
		for (int i =0; i < capacityLeft; i++) {
			this.center.addVehicle(new mockCounterVehicle());
		}
		assertThrows(FullCenterException.class, () -> this.center.addVehicle(new mockCounterVehicle()));
		
	}
	
	@Test
	public void testAddVehicleAddTheControlCenterOnObserverOnTheVehicleState() {
		Vehicle v = new mockCounterVehicle();
		this.center.addStation(this.createMockRentalStation("", 12));
		this.center.addVehicle(v);
		
		assertTrue(v.getVehicleState().getObservers().contains(this.center));
	}
	
	@Test
	public void testRemoveVehicleExceptionWhenVehicleIsNotManagedByTheCenter() {
		//A new vehicle can't be known to the center
		assertThrows(NoSuchElementException.class, () -> this.center.removeVehicle(new mockCounterVehicle()));
	}
	
	@Test
	public void testAddStation_AddStationCapacityToTheControlCenter() {
		int toAdd = 12;
		int capacity = this.center.getMaxVehicleCapacity();
		this.center.addStation(this.createMockRentalStation("", toAdd));
		
		assertEquals(capacity + toAdd, this.center.getMaxVehicleCapacity());
	}
	
	@Test
	public void testAddStationThrowsExceptionWhenStationNotEmpty() {
		RentalStation station = this.createMockRentalStation("", 12);
		station.returnVehicle(new mockCounterVehicle());
		assertThrows(IllegalArgumentException.class, () -> this.center.addStation(station)) ;
	}
	
	@Test
	public void testAddStationAddTheControlCenterOnObserverOnTheStation() {
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		
		assertTrue(station.getObservers().contains(this.center));
	}
	
	@Test
	public void testRemoveStationThrowsExceptionIfTheStationIsNotManagedByTheControlCenter() {
		//A new station can't be known to the station
		assertThrows(NoSuchElementException.class, () -> this.center.removeStation(this.createMockRentalStation("", 12)));
	}
	
	@Test
	public void testRemoveStationThrowsExceptionWhenCannotBeRemoved() {
		//Station creation
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		this.center.addVehicle(new mockCounterVehicle());
		
		//making sure the capacity of the station is essential for the control center
		int toAdd = this.center.getLeftVehicleCapacity();
		for (int i = 0; i < toAdd ; i++) {
			this.center.addVehicle(new mockCounterVehicle());
		}
		assertThrows(IllegalStateException.class, () -> this.center.removeStation(station)) ;
	}
	
	@Test
	public void testRemoveStationKeepTheVehiclesIfTheStationIsRemovedButHasVehicle() {
		// verifying if the controlCenter has no station before
		assertEquals(this.center.getStations().size(), 0);
		
		//Station creation
		int toAdd = 12;
		RentalStation station1 = this.createMockRentalStation("", toAdd);
		RentalStation station2 = this.createMockRentalStation("", toAdd);
		this.center.addStation(station1);
		this.center.addStation(station2);
		
		//making sure both Station have vehicle
		for (int i = 0; i < toAdd + 1; i++) {
			this.center.addVehicle(new mockCounterVehicle());
		}
		
		//removing a vehicle from station1 so the station 2 still have at least 1
		this.center.removeVehicle(station1.getVehicles().get(0));
		
		// now only one station is necessary for the capacity
		// so removing the second station should not be a problem
		this.center.removeStation(station2);
		
		// we just need to know if all the vehicle of the control center are in the only station managed
		assertEquals(this.center.getVehicles().size(), station1.getVehicles().size());
	}
	
	
	@Test
	public void testReactToReturnVehicleExceptionForVehicle() {
		//making sure the station exist to capture the right exception
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		// a new vehicle should not be known by the center
		assertThrows(NoSuchElementException.class, () -> this.center.reactToReturnVehicleStation(station,new mockCounterVehicle()));
	}
	
	@Test
	public void testReactToReturnVehicleExceptionForStation() {
		//making sure the vehicle exist to capture the right exception
		this.center.addStation(this.createMockRentalStation("", 12));
		Vehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		// a new station should not be known by the center
		assertThrows(NoSuchElementException.class, () -> this.center.reactToReturnVehicleStation(this.createMockRentalStation("", 12),vehicle));
	}
	
	@Test
	public void testReactToReturnVehicleApplyTheRentedTimeOnTheVehicle() {
		//making sure the center has only one station
		assertEquals(0,this.center.getStations().size());
		//adding the station and the vehicle
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		mockCounterVehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		
		int used = vehicle.number_period_used;
		
		// making it rented
		// (we suppose here that reactToRentVehicleStation put the vehicle on rented,
		// and apply period increments the rented duration by one)
		this.center.reactToRentVehicleStation(station, vehicle);
		this.center.applyPeriod();
		
		this.center.reactToReturnVehicleStation(station, vehicle);
		
		assertEquals(used +1 , vehicle.number_period_used);
	}
	
	@Test
	public void testReactToRentVehicleExceptionForVehicle() {
		//making sure the station exist to capture the right exception
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		// a new vehicle should not be known by the center
		assertThrows(NoSuchElementException.class, () -> this.center.reactToRentVehicleStation(station,new mockCounterVehicle()));
	}
	
	@Test
	public void testReactToRentVehicleExceptionForStation() {
		//making sure the vehicle exist to capture the right exception
		this.center.addStation(this.createMockRentalStation("", 12));
		Vehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		// a new station should not be known by the center
		assertThrows(NoSuchElementException.class, () -> this.center.reactToRentVehicleStation(this.createMockRentalStation("", 12),vehicle));
	}
	
	@Test
	public void testReactToRentVehicleAddingTheVehicleToRented() {
		//making sure the vehicle exist to capture the right exception
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		Vehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		
		this.center.reactToRentVehicleStation(station, vehicle);
		
		//making sure the vehicle has been set to rented
		assertEquals(0, this.center.getRentedVehiclesDuration().get(vehicle));
		
	}
	
	@Test
	public void testApplyPeriodIncrementsRentedDuration() {
		//making sure the vehicle exist to capture the right exception
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		Vehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		
		this.center.reactToRentVehicleStation(station, vehicle);
		
		//making sure the vehicle has been set to rented, with 0 as number of period
		assertEquals(0, this.center.getRentedVehiclesDuration().get(vehicle));
		
		this.center.applyPeriod();
		assertEquals(1, this.center.getRentedVehiclesDuration().get(vehicle));
	}
	
	@Test
	public void testApplyPeriodCheckStolenVehicle() {
		//making sure the vehicle exist to capture the right exception
		assertEquals(0, this.center.getStations().size());
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		Vehicle vehicle = new mockCounterVehicle();
		this.center.addVehicle(vehicle);
		
		//should be added to the station, because the center has only this station
		station.removeVehicle(vehicle);
		
		this.center.applyPeriod();
		
		assertTrue(vehicle.getVehicleState() instanceof VehicleStolenState);
	}
	
	@Test
	public void testApplyPeriodFullStations() {
		int toAdd = 12;
		RentalStation station = this.createMockRentalStation("", toAdd);
		this.center.addStation(station);
		
		for (int i =0; i < toAdd; i++) {
			this.center.addVehicle(new mockCounterVehicle());
		}

		this.center.applyPeriod();
		
		//verifying the station has been added, and that it is considered to be full for 1 period
		assertEquals(1, this.center.getFullStationsDuration().get(station));
	}
	
	@Test
	public void testApplyPeriodLaunchReallocationIfAStationIsFullForTooLong() {
		//Adding the station
		int toAdd = 12;
		RentalStation station = this.createMockRentalStation("", toAdd);
		this.center.addStation(station);
		
		//setting a reallocationMethod to count the use of the method
		MockReallocationMethod realloc = new MockReallocationMethod();
		this.center.setReallocationMethod(realloc);
		
		int count = realloc.count_reallocate;
		
		// making sure the station is full
		for (int i =0; i < toAdd; i++) {
			this.center.addVehicle(new mockCounterVehicle());
		}
		assertEquals(this.center.getLeftVehicleCapacity(), this.center.getMaxVehicleCapacity());
		
		//applying as much period as needed 
		for (int i = 0; i < this.center.MAX_FULL_DURATION; i++) {
			this.center.applyPeriod();
		}
		
		assertEquals(count + 1, realloc.count_reallocate);
	}
	
	@Test
	public void testApplyPeriodEmptyStations() {
		RentalStation station = this.createMockRentalStation("", 12);
		this.center.addStation(station);
		
		this.center.applyPeriod();
		
		//verifying the station has been added, and that it is considered to be empty for 1 period
		assertEquals(1, this.center.getEmptyStationsDuration().get(station));
	}
	
	@Test
	public void testApplyPeriodLauchReallocationIfAStationIsEmptyForTooLong() {
		//Adding the station
		int toAdd = 12;
		RentalStation station = this.createMockRentalStation("", toAdd);
		this.center.addStation(station);
		
		//setting a reallocationMethod to count the use of the method
		MockReallocationMethod realloc = new MockReallocationMethod();
		this.center.setReallocationMethod(realloc);
				
		int count = realloc.count_reallocate;
		
		//applying as much period as needed 
		for (int i = 0; i < this.center.MAX_EMPTY_DURATION; i++) {
			this.center.applyPeriod();
		}
		
		assertEquals(count + 1, realloc.count_reallocate);
	}
	
	@Test
	public void testApplyPeriodUseApplyWorkersEffects() {
		MockControlCenter center = new MockControlCenter(null);
		int count = center.count_applyWorker;
		
		center.applyPeriod();
		
		assertEquals(count + 1, center.count_applyWorker);
	}
	
	@Test
	public void testApplyPeriodUseApplyPeriodOfStations() {
		MockRentalStation station = this.createMockRentalStation("", 12);
		
		int count = station.count_applyPeriod;
		
		this.center.addStation(station);
		
		this.center.applyPeriod();
		
		assertEquals(count + 1, station.count_applyPeriod);
	}


}
