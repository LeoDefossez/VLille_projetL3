package Vlille;

import Vlille.actor.VehicleEmplacement;

public class MockRentalStation extends RentalStation {

	public int count_applyPeriod;
	
	protected MockRentalStation(String id, int capacity, VehicleEmplacement[] emplacements)
			throws IllegalArgumentException {
		super(id, capacity, emplacements);
		this.count_applyPeriod = 0;
	}
	
	@Override
	public void applyPeriod() {
		super.applyPeriod();
		this.count_applyPeriod++;
	}
}
