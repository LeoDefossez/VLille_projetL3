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
}

