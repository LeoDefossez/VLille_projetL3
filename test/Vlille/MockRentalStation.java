package Vlille;

import Vlille.actor.VehicleEmplacement;

public class MockRentalStation extends RentalStation {

	protected MockRentalStation(String id, int capacity, VehicleEmplacement[] emplacements)
			throws IllegalArgumentException {
		super(id, capacity, emplacements);
	}

}
