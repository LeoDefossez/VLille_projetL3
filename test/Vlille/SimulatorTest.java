package Vlille;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.controlCenter.ControlCenterUnlimitedWorker;
import Vlille.displayer.TerminalDisplayer;
import Vlille.redistributionMethod.RedistributionRandom;
import Vlille.rentalStation.RentalStationALLInOne;
import Vlille.vehicle.MockClassicalVehicle;

public class SimulatorTest {
	
	private Simulator sim;
	private ControlCenter center;
	
	@BeforeEach
	public void before() {
		this.center = new ControlCenterUnlimitedWorker(new RedistributionRandom());
		this.sim = new Simulator(this.center,new TerminalDisplayer());
	}
	
	@Test
	public void testSimulateOnePeriodUseApplyPeriodFromControlCenter() {
		MockControlCenter center = new MockControlCenter(null);
		Simulator sim = new Simulator(center,new TerminalDisplayer());
		
		int count = center.count_applyPeriod;
		sim.simulateOnePeriod();
		assertEquals(count +1, center.count_applyPeriod);
	}
	
	@Test
	public void testVerifyStationWithOneVehicleAddVehicleThatAreAlone() {
		this.center.addStation(new RentalStationALLInOne("", 12));
		
		Vehicle v = new MockClassicalVehicle();
		this.center.addVehicle(v);
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		assertEquals(this.sim.getAloneVehicles().get(0).getFirst(), v);
		assertEquals(this.sim.getAloneVehicles().get(0).getSecond(), 1);
		
	}
	
	@Test
	public void testVerifyStationWithOneVehicleDoesNotAddAVehicleIfThereAreTwoVehicle() {
		this.center.addStation(new RentalStationALLInOne("", 12));
		
		this.center.addVehicle(new MockClassicalVehicle());
		this.center.addVehicle(new MockClassicalVehicle());
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		assertEquals(0,this.sim.getAloneVehicles().size());
	}
	
	@Test
	public void testVerifyStationWithOneVehicleResetTimeWhenTheAloneVehicleIsntTheSame() {
		this.center.addStation(new RentalStationALLInOne("", 12));
		
		Vehicle v = new MockClassicalVehicle();
		this.center.addVehicle(v);
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		//verification
		assertEquals(this.sim.getAloneVehicles().get(0).getSecond(), 1);
		
		this.center.removeVehicle(v);
		
		//creation of a new vehicle
		v = new MockClassicalVehicle();
		this.center.addVehicle(v);
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		assertEquals(this.sim.getAloneVehicles().get(0).getSecond(), 1);
	}
	
	@Test
	public void testVerifyStationWithOneVehicleRemoveTheVehicleIfNotAloneAnymore() {
		this.center.addStation(new RentalStationALLInOne("", 12));
		
		this.center.addVehicle(new MockClassicalVehicle());
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		//verification
		assertEquals(this.sim.getAloneVehicles().get(0).getSecond(), 1);
		
		//creation of a new vehicle
		this.center.addVehicle(new MockClassicalVehicle());
		
		//the vehicle should be alone
		this.sim.verifyStationWithOneVehicle();
		
		assertEquals(0,this.sim.getAloneVehicles().size());
	}

}
