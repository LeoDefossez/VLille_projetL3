package Vlille;

public class MockControlCenter extends ControlCenter {

	public int count_applyWorker;
	public int count_applyPeriod;
	
	public MockControlCenter(ReallocationMethod reacMethod) {
		super(reacMethod);
		this.count_applyWorker = 0;
		this.count_applyPeriod = 0;
	}
	
	@Override
	public void applyPeriod() {
		super.applyPeriod();
		this.count_applyPeriod++;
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
