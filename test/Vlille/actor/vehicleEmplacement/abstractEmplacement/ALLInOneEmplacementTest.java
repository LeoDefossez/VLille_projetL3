package Vlille.actor.vehicleEmplacement.abstractEmplacement;

import Vlille.Actor;
import Vlille.actor.vehicleEmplacement.AbstractEmplacementTest;

class ALLInOneEmplacementTest extends AbstractEmplacementTest {

	@Override
	protected Actor createActor() {
		return new ALLInOneEmplacement();
	}

}
