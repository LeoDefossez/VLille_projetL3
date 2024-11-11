package Vlille.rentalStation;

import Vlille.RentalStation;
import Vlille.RentalStationTest;

public class RentalStationALLInOneTest extends RentalStationTest {

	@Override
	protected RentalStation CreateRentalStation() {
		return new RentalStationALLInOne("", 15);
	}

}
