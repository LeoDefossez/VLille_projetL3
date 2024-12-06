package Vlille;

import Vlille.controlCenter.ControlCenterUnlimitedWorker;
import Vlille.displayer.TerminalDisplayer;
import Vlille.redistributionMethod.RedistributionRandom;
import Vlille.rentalStation.RentalStationALLInOne;
import Vlille.vehicle.bike.ClassicalBike;
import Vlille.vehicle.bike.ElectricalBike;
import Vlille.vehicle.bike.bikeEquipment.Basket;
import Vlille.vehicle.bike.bikeEquipment.LuggageRack;

/**
 * main class of the program
 */
public class VlilleMain {
	
	/**
	 * main method for the program
	 * @param args all arguments for the main class
	 */
	public static void main(String[] args) {
		RedistributionMethod reacMethod = new RedistributionRandom();
		ControlCenter center = new ControlCenterUnlimitedWorker(reacMethod);
		Displayer displayer = new TerminalDisplayer();
		
		
		// adding some stations to the center
		center.addStation(new RentalStationALLInOne("station_1", 12));
		center.addStation(new RentalStationALLInOne("station_2", 18));
		center.addStation(new RentalStationALLInOne("station_3", 10));
		
		// adding some vehicles to the center
		for(int i =0 ; i < 10; i++) {
			center.addVehicle(new ClassicalBike());
			center.addVehicle(new ElectricalBike());
		}
		
		//adding some vehicles with equipments
		center.addVehicle(new LuggageRack(new ClassicalBike()));
		center.addVehicle(new LuggageRack(new ElectricalBike()));
		center.addVehicle(new Basket(new ClassicalBike()));
		center.addVehicle(new Basket(new ElectricalBike()));
		center.addVehicle(new LuggageRack(new Basket(new ElectricalBike())));
		
		//creation of the simulation
		Simulator sim = new Simulator(center, displayer);
		sim.simulatePeriods(100);
	}

}
