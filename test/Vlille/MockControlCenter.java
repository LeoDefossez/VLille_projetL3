package Vlille;

public class MockControlCenter extends ControlCenter {

	public int count_applyWorker;
	public int count_applyPeriod;
	
	public MockControlCenter(RedistributionMethod reacMethod) {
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
	public void reactToAddDischargedState(Vehicle vehicle) {
		// Nothing
		
	}

	@Override
	public void reactToAddBrokenState(Vehicle vehicle) {
		// Nothing
		
	}

	@Override
	public void reactToAddStolenState(Vehicle vehicle) {
		// Nothing
		
	}

	@Override
	public void reactToAddMaintenanceState(Vehicle vehicle) {
		// TODO Auto-generated method stub
		
	}

}
