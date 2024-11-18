package Vlille.reallocationMethod;

import Vlille.ReallocationMethod;
import Vlille.ReallocationMethodTest;

public class ReallocationRandomTest extends ReallocationMethodTest {

	@Override
	protected ReallocationMethod createMethod() {
		return new ReallocationRandom();
	}


}
