package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.exceptions.FullCenterException;
import Vlille.rentalStation.RentalStationALLInOne;
import Vlille.vehicle.mockCounterVehicle;

public abstract class ControlCenterTest {
	
	protected ControlCenter center;
	
	@BeforeEach
	public void before() {
		this.center = this.createControlCenter();
	}
	
	protected abstract ControlCenter createControlCenter();
	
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
		this.center.addStation(new RentalStationALLInOne("", toAdd));
		
		assertEquals(capacity + toAdd, this.center.getMaxVehicleCapacity());
	}
	
	@Test
	public void testAddStationThrowsExceptionWhenStationNotEmpty() {
		RentalStation station = new RentalStationALLInOne("", 12);
		station.returnVehicle(new mockCounterVehicle());
		assertThrows(IllegalArgumentException.class, () -> this.center.addStation(station)) ;
	}
	
	@Test
	public void testAddStationAddTheControlCenterOnObserverOnTheStation() {
		RentalStation station = new RentalStationALLInOne("", 12);
		this.center.addStation(station);
		
		assertTrue(station.getObservers().contains(this.center));
	}
	
	@Test
	public void testRemoveStationThrowsExceptionIfTheStationIsNotManagedByTheControlCenter() {
		//A new station can't be known to the station
		assertThrows(NoSuchElementException.class, () -> this.center.removeStation(new RentalStationALLInOne("", 12)));
	}
	
	@Test
	public void testRemoveStationThrowsExceptionWhenCannotBeRemoved() {
		//Station creation
		RentalStation station = new RentalStationALLInOne("", 12);
		station.returnVehicle(new mockCounterVehicle());
		this.center.addStation(station);
		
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
		RentalStation station1 = new RentalStationALLInOne("", toAdd);
		RentalStation station2 = new RentalStationALLInOne("", toAdd);
		this.center.addStation(station1);
		this.center.addStation(station2);
		
		//making sure both Station have vehicle
		for (int i = 0; i < toAdd + 1 ; i++) {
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
	public void testGetRentingDurationThrowsExceptionWhenTheVehicleIsNotManagedByTheCenter() {
		//A new vehicle can't be known to the center
		assertThrows(NoSuchElementException.class, () -> this.center.getRentingDuration(new mockCounterVehicle()));
	}
	
	@Test
	public void testGetRentingDurationThrowsExceptionWhenTheVehicleIsNotActuallyRented() {
		//A new vehicle can't be known to the center
		Vehicle v = new mockCounterVehicle();
		this.center.addStation(new RentalStationALLInOne("", 12));
		this.center.addVehicle(v);
		assertThrows(NoSuchElementException.class, () -> this.center.getRentingDuration(v));
	}
	
	
	@Test
	public void testReactTo() {
		//TODO
		fail();
	}
	
	@Test
	public void testApplyPeriod() {
		//TODO
		fail();
	}

}
