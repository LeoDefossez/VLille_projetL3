package Vlille.vehicle;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.MockCounterVehicleStateObserver;
import Vlille.Vehicle;
import Vlille.VehicleStateObserver;
import Vlille.vehicle.vehicleState.vehicleUsableState.MockCounterVehicleState;

public abstract class VehicleStateTest {
	
	protected VehicleState state;
	protected ElectricalVehicle elecV;
	protected VehicleState elecState;
	
	@BeforeEach
	public void before() {
		this.state = createState(new MockClassicalVehicle());
		this.elecV = new MockElectricalVehicle();
		this.elecState = createState(this.elecV);
		this.elecV.setVehicleState(this.elecState);
	}

	protected abstract VehicleState createState(Vehicle v);
	
	@Test
	public void testUseThrowsExceptionWhenPeriodIsZero() {
		assertThrows(IllegalArgumentException.class ,() -> this.state.use(0));
	}
	
	@Test
	public void testUseThrowsExceptionWhenPeriodIsNegative() {
		assertThrows(IllegalArgumentException.class ,() -> this.state.use(-1));
	}
	
	
	@Test
	public void testUpdateBatteryThrowsExceptionWhenVehicleIsNotElectrical() {
		Vehicle v = new MockClassicalVehicle();
		VehicleState s = this.createState(v);
		assertThrows(IllegalStateException.class ,() -> s.updateBattery());
	}
	
	
	
	@Test
	public void testUpdateAllUseAllUpdates() {
		MockCounterVehicleState state = new MockCounterVehicleState(null);
		int count_battery_before = state.count_updateBattery;
		int count_durability_before = state.count_updateDurability;
		
		state.updateAll();
		assertEquals(count_battery_before+1, state.count_updateBattery);
		assertEquals(count_durability_before+1, state.count_updateDurability);
	}
	
	@Test
	public void TestChangeToNormalStateConserveObservers(){
		this.state.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.state.getObservers();
		this.state.changeToNormalState();
		
		assertEquals(this.state.getObservers(), obs);
	}
	
	@Test
	public void TestChangeToBrokenStateConserveObservers(){
		this.state.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.state.getObservers();
		this.state.changeToBrokenState();
		
		assertEquals(this.state.getObservers(), obs);
	}
	
	@Test
	public void TestChangeToDischargedStateConserveObservers(){
		this.state.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.state.getObservers();
		this.state.changeToDischargedState();
		
		assertEquals(this.state.getObservers(), obs);
	}
	
	@Test
	public void TestChangeToMaintenanceStateConserveObservers(){
		this.state.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.state.getObservers();
		this.state.changeToMaintenanceState();
		
		assertEquals(this.state.getObservers(), obs);
	}
	
	@Test
	public void TestChangeToStolenStateConserveObservers(){
		this.state.addObserver(new MockCounterVehicleStateObserver());
		
		List<VehicleStateObserver> obs = this.state.getObservers();
		this.state.changeToStolenState();
		
		assertEquals(this.state.getObservers(), obs);
	}
	
	
	
}

