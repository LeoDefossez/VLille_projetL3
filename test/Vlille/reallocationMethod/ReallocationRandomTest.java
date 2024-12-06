package Vlille.reallocationMethod;

import Vlille.RedistributionMethod;
import Vlille.redistributionMethod.RedistributionRandom;
import Vlille.RedistributionMethodTest;

public class ReallocationRandomTest extends RedistributionMethodTest {

	@Override
	protected RedistributionMethod createMethod() {
		return new RedistributionRandom();
	}


}
