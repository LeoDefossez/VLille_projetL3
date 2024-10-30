package Vlille.vehicle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;

public abstract class VehicleStateTest {
	
	protected VehicleState state;
	
	@BeforeEach
	public void before() {
		this.state = createState(new MockClassicalVehicle());
	}

	protected abstract VehicleState createState(Vehicle v);
	
	@Test
	public void testUseThrowsExceptionWhenNotUsable() {
		this.state.getVehicle().setDurability(0);
		assertThrows(IllegalStateException.class ,() -> this.state.use(1));
	}
	
	@Test
	public void testUseThrowsExceptionWhenPeriodIsZero() {
		assertThrows(IllegalArgumentException.class ,() -> this.state.use(0));
	}
	
	@Test
	public void testUseThrowsExceptionWhenPeriodIsNegative() {
		assertThrows(IllegalArgumentException.class ,() -> this.state.use(-1));
	}
	
	@Test
	public void testUseReduceDurabilityForClassicalVehicles() {
		Vehicle v = new MockClassicalVehicle();
		VehicleState s = this.createState(v);
		int dura = v.getDurability();
		s.use(1);
		assertNotEquals(dura, v.getDurability());
	}
	
	@Test
	public void testUseReduceDurabilityANDBatteryForClassicalVehicles() {
		ElectricalVehicle v = new MockElectricalVehicle();
		VehicleState s = this.createState(v);
		
		int dura = v.getDurability();
		int bat = v.getBattery();
		s.use(1);
		assertNotEquals(dura, v.getDurability());
		assertNotEquals(bat, v.getBattery());
	}
	
	
	@Test
	public void testUpdateBatteryThrowsExceptionWhenVehicleIsNotElectrical() {
		Vehicle v = new MockClassicalVehicle();
		VehicleState s = this.createState(v);
		assertThrows(IllegalStateException.class ,() -> s.updateBattery());
	}
}

