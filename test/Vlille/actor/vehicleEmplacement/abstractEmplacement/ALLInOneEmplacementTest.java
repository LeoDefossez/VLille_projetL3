package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.actor.VehicleEmplacement;
import Vlille.actor.vehicleEmplacement.AbstractEmplacementTest;
import Vlille.actor.vehicleEmplacement.abstractEmplacement.ALLInOneEmplacement;

class ALLInOneEmplacementTest extends AbstractEmplacementTest {

	@Override
	protected VehicleEmplacement createEmplacement() {
		// TODO Auto-generated method stub
		return new ALLInOneEmplacement();
	}

}
