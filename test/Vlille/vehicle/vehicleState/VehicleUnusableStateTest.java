package Vlille.vehicle.vehicleState;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import Vlille.vehicle.VehicleStateTest;

public abstract class VehicleUnusableStateTest extends VehicleStateTest {

	@Test
	public void testUseThrowsExceptionWhenNotUsable() {
		this.state.getVehicle().setDurability(0);
		assertThrows(IllegalStateException.class ,() -> this.state.use(1));
	}

}
