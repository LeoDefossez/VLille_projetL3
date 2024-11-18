package Vlille;

public class MockControlCenter extends ControlCenter {

	int count_applyWorker;
	
	public MockControlCenter(ReallocationMethod reacMethod) {
		super(reacMethod);
		this.count_applyWorker = 0;
	}

	@Override
	public void reactToNormalState(Vehicle vehicle) {
		// Nothing

	}

	@Override
	public void reactToDischargedState(Vehicle vehicle) {
		// Nothing

	}

	@Override
	public void reactToBrokenState(Vehicle vehicle) {
		// Nothing

	}

	@Override
	public void reactToStolenState(Vehicle vehicle) {
		// Nothing

	}

	@Override
	public void reactToMaintenanceState(Vehicle vehicle) {
		// Nothing

	}

	@Override
	protected void applyWorkerEffects() {
		this.count_applyWorker++;
	}

}
