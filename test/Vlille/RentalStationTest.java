package Vlille;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public abstract class RentalStationTest {

	protected RentalStation station;
	
	@BeforeEach
	public void before() {
		this.station = CreateRentalStation();
	}
	
	protected abstract RentalStation CreateRentalStation();

	@Test
	public void testConstructorThrowsExceptionWhenCapacityNotBetween10and20() {
		assertThrows(IllegalArgumentException.class , () -> new RentalStation("test",9));
		assertThrows(IllegalArgumentException.class , () -> new RentalStation("test",11));
	}
	
	 @Test
	 public void testApplyPeriod() {
		 
	 }
}
