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
	protected void applyWorkerEffects() {
		this.count_applyWorker++;
	}

	@Override
	public void reactAddDischargedState(Vehicle vehicle) {
		// Nothing
		
	}

	@Override
	public void reactAddBrokenState(Vehicle vehicle) {
		// Nothing
		
	}

	@Override
	public void reactAddStolenState(Vehicle vehicle) {
		// Nothing
		
	}

}
