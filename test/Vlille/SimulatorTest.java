package Vlille;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import Vlille.controlCenter.ControlCenterUnlimitedWorker;
import Vlille.displayer.TerminalDisplayer;
import Vlille.reallocationMethod.ReallocationRandom;

public class SimulatorTest {
	
	private Simulator sim;
	
	@BeforeEach
	public void before() {
		ControlCenter center = new ControlCenterUnlimitedWorker(new ReallocationRandom());
		this.sim = new Simulator(center,new TerminalDisplayer());
	}
	
	@Test
	public void testSimulateOnePeriodUseApplyPeriodFromControlCenter() {
		MockControlCenter center = new MockControlCenter(null);
		Simulator sim = new Simulator(center,new TerminalDisplayer());
		
		int count = center.count_applyPeriod;
		sim.simulateOnePeriod();
		assertEquals(count +1, center.count_applyPeriod);
	}
}
