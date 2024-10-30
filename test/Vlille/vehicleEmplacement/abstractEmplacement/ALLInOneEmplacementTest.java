package Vlille.vehicleEmplacement.abstractEmplacement;

import Vlille.VehicleEmplacement;
import Vlille.vehicleEmplacement.AbstractEmplacementTest;

class ALLInOneEmplacementTest extends AbstractEmplacementTest {

	@Override
	protected VehicleEmplacement createEmplacement() {
		// TODO Auto-generated method stub
		return new ALLInOneEmplacement();
	}

}
