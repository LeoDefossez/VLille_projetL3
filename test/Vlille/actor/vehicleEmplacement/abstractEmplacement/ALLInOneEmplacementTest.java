package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.AbstractEmplacementTest;

class ALLInOneEmplacementTest extends AbstractEmplacementTest {

	@Override
	protected VehicleEmplacement createEmplacement() {
		return new ALLInOneEmplacement();
	}

}
