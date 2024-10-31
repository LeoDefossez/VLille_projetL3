package Vlille.vehicle.vehicleState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Vlille.Vehicle;
import Vlille.vehicle.ElectricalVehicle;
import Vlille.vehicle.MockElectricalVehicle;
import Vlille.vehicle.VehicleState;
import Vlille.vehicle.VehicleStateTest;
import Vlille.vehicle.vehicleState.vehicleUnusableState.VehicleDischargedState;

class VehicleDischargedStateTest extends VehicleStateTest {
	private ElectricalVehicle elecV;
	private VehicleState elecState;
	
	@BeforeEach
	public void before() {
		super.before();
		this.elecV = new MockElectricalVehicle();
		this.elecState = new VehicleDischargedState(this.elecV);
	}
	
	@Override
	protected VehicleState createState(Vehicle v) {
		return new VehicleDischargedState(v) ;
	}
	
	
	@Test
	public void testUpdateDurabilityDoNotChangeStateWhenDurabilityIsNotZero() {
		this.elecV.setDurability(1);
		this.elecState.updateDurability();
		assertSame(this.elecState, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateDurabilityChangeStateWhenDurabilityIsZero() {
		this.elecV.setDurability(0);
		this.elecState.updateDurability();
		assertNotSame(this.elecState, elecV.getVehicleState());
	}
	
	@Test
	public void testUpdateBatteryChangeStateWhenBatteryIsNotZero() {
		this.elecV.setBattery(1);
		this.elecState.updateBattery();
		assertNotSame(this.elecState, elecV.getVehicleState());
	}

}
