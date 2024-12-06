package Vlille.reallocationMethod;

import Vlille.RedistributionMethod;
import Vlille.redistributionMethod.RedistributionRandom;
import Vlille.ReallocationMethodTest;

public class ReallocationRandomTest extends ReallocationMethodTest {

	@Override
	protected RedistributionMethod createMethod() {
		return new RedistributionRandom();
	}


}
