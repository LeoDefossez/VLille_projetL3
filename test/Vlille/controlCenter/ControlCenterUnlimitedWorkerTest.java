package Vlille.controlCenter;

import Vlille.ControlCenter;
import Vlille.ControlCenterTest;
import Vlille.redistributionMethod.RedistributionRandom;

public class ControlCenterUnlimitedWorkerTest extends ControlCenterTest {

	@Override
	protected ControlCenter createControlCenter() {
		return new ControlCenterUnlimitedWorker(new RedistributionRandom());
	}

}
