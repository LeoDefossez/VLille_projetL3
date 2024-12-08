package Vlille.redistributionMethod;

import Vlille.RedistributionMethod;
import Vlille.RedistributionMethodTest;

public class RedistributionRandomTest extends RedistributionMethodTest {

	@Override
	protected RedistributionMethod createMethod() {
		return new RedistributionRandom();
	}


}
