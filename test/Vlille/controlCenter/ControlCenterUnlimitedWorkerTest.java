package Vlille.controlCenter;

import Vlille.ControlCenter;
import Vlille.ControlCenterTest;
import Vlille.MockReallocationMethod;
import Vlille.reallocationMethod.ReallocationRandom;

public class ControlCenterUnlimitedWorkerTest extends ControlCenterTest {

	@Override
	protected ControlCenter createControlCenter() {
		return new ControlCenterUnlimitedWorker(new ReallocationRandom());
	}

}
