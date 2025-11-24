package griffith;

import java.util.ArrayList;
import java.util.Scanner;

//Buse Nur Shen - 3135928

public class Map {

//	 This method calculates the distance between two geographical locations using
//     the Haversine formula, which accounts for the curvature of the Earth.
	public static double distance(Location first, Location second) {
		double lat1 = first.getLatitude();
		double lon1 = first.getLongitude();
		double lat2 = second.getLatitude();
		double lon2 = second.getLongitude();

		// distance between latitudes and longitudes
		double dLat = Math.toRadians(lat2 - lat1);
		double dLon = Math.toRadians(lon2 - lon1);

		// convert to radians
		lat1 = Math.toRadians(lat1);
		lat2 = Math.toRadians(lat2);

		// apply formulae
		double a = Math.pow(Math.sin(dLat / 2), 2) + Math.pow(Math.sin(dLon / 2), 2) * Math.cos(lat1) * Math.cos(lat2);
		double rad = 6371; // Radius of the Earth in kilometers
		double c = 2 * Math.asin(Math.sqrt(a));
		return rad * c;
	}

//	 This method displays a menu for the user to choose actions such as finding
//     a building by eircode, getting eircode by coordinates, calculating distances
//     between buildings, or quitting the program.
	public static void menu(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings) {

		Scanner userChoice = new Scanner(System.in);
		String choice;

		do {
			System.out
					.println("1. Find a building by its eircode." + '\n' + "2. Get a building's eircode by coordinates."
							+ '\n' + "3. Get distance between two buildings." + '\n' + "4. Quit" + '\n');

			System.out.print("Enter your choice: ");
			choice = userChoice.nextLine();
			System.out.println("");

			while (!(choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4"))) {
				System.out.print("Invalid number. Please enter a valid number: ");
				choice = userChoice.nextLine();
				System.out.println("");
			}

			switch (choice) {
			case "1":
				// Find building by its eircode
				findBuildingByEircode(residentialBuildings, commercialBuildings, userChoice);
				break;
			case "2":
				// Find eircode by coordinates
				findEircodeByCoordinates(residentialBuildings, commercialBuildings, userChoice);
				break;

			case "3":
				// Calculate distance between two buildings based on their eircodes
				System.out.print("Enter first eircode: ");
				String firstEircode = userChoice.nextLine().toLowerCase().replaceAll("\\s", "");
				System.out.print("Enter second eircode: ");
				String secondEircode = userChoice.nextLine().toLowerCase().replaceAll("\\s", "");

				ResidentialBuilding firstResBuilding = null, secondResBuilding = null;
				CommercialBuilding firstComBuilding = null, secondComBuilding = null;

				// Check if eircodes match any residential buildings
				for (ResidentialBuilding building : residentialBuildings) {
					String buildingEircode = building.getAddress().getEircode().toLowerCase().replaceAll("\\s", "");
					if (buildingEircode.equals(firstEircode)) {
						firstResBuilding = building;
					}
					if (buildingEircode.equals(secondEircode)) {
						secondResBuilding = building;
					}
				}

				// Check if eircodes match any commercial buildings
				for (CommercialBuilding building : commercialBuildings) {
					String buildingEircode = building.getAddress().getEircode().toLowerCase().replaceAll("\\s", "");
					if (buildingEircode.equals(firstEircode)) {
						firstComBuilding = building;
					}
					if (buildingEircode.equals(secondEircode)) {
						secondComBuilding = building;
					}
				}

				Location firstLocation = null, secondLocation = null;

                // Assign location values if buildings are found
				if (firstResBuilding != null) {
					firstLocation = firstResBuilding.getAddress().getLocation();
				} else if (firstComBuilding != null) {
					firstLocation = firstComBuilding.getAddress().getLocation();
				}

				if (secondResBuilding != null) {
					secondLocation = secondResBuilding.getAddress().getLocation();
				} else if (secondComBuilding != null) {
					secondLocation = secondComBuilding.getAddress().getLocation();
				}

                // Calculate and print the distance if both buildings are found
				if (firstLocation != null && secondLocation != null) {
					double distance = distance(firstLocation, secondLocation);
					System.out.println("Distance between buildings: " + String.format("%.2f", distance) + " km");
				} else {
					System.out.println("One or both of the eircodes could not be found.");
				}
				System.out.println("");
				break;

			case "4":

				break;
			}
		} while (!choice.equals("4"));

	}

    // This method searches for a building based on the provided eircode.
	public static void findBuildingByEircode(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, Scanner userChoice) {
		System.out.print("Enter eircode: ");
		String inputEircode = userChoice.nextLine().toLowerCase().replaceAll("\\s", "");
		System.out.println("");

        // Search through residential buildings
		ResidentialBuilding resBuildingFound = null;
		for (ResidentialBuilding building : residentialBuildings) {
			String buildingEircode = building.getAddress().getEircode().toLowerCase().replaceAll("\\s", "");
			if (buildingEircode.equals(inputEircode)) {
				resBuildingFound = building;
				break;
			}
		}

        // Search through commercial buildings
		CommercialBuilding comBuildingFound = null;
		for (CommercialBuilding building : commercialBuildings) {
			String buildingEircode = building.getAddress().getEircode().toLowerCase().replaceAll("\\s", "");
			if (buildingEircode.equals(inputEircode)) {
				comBuildingFound = building;
				break;
			}
		}

        // Print information if a building is found, otherwise inform the user
		if (resBuildingFound != null) {
			System.out.println("Residential Building Found:");
			System.out.println("Name: " + resBuildingFound.getName());
			System.out.println("Address: " + resBuildingFound.getAddress().getStreetName() + ", "
					+ resBuildingFound.getAddress().getCity_town() + ", " + resBuildingFound.getAddress().getEircode());
			System.out.println("");
		} else if (comBuildingFound != null) {
			System.out.println("Commercial Building Found:");
			System.out.println("Name: " + comBuildingFound.getName());
			System.out.println("Address: " + comBuildingFound.getAddress().getStreetName() + ", "
					+ comBuildingFound.getAddress().getCity_town() + ", " + comBuildingFound.getAddress().getEircode());
			System.out.println("Opening Hours: " + comBuildingFound.getOpeningHours());
			System.out.println("Website: " + comBuildingFound.getWebsiteUrl());
			System.out.println("");
		} else {
			System.out.println("No building found with the given Eircode.");
			System.out.println("");
		}
	}

	// This method searches for a building based on geographical coordinates
    // (latitude and longitude).
	public static void findEircodeByCoordinates(ArrayList<ResidentialBuilding> residentialBuildings,
			ArrayList<CommercialBuilding> commercialBuildings, Scanner userChoice) {
		double inputLatitude = 0;
		double inputLongitude = 0;

		while (true) {
			try {
				System.out.print("Enter latitude: ");
				inputLatitude = Double.parseDouble(userChoice.nextLine());
				break;
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid number for latitude.");
			}
		}

		while (true) {
			try {
				System.out.print("Enter longitude: ");
				inputLongitude = Double.parseDouble(userChoice.nextLine());
				break;
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a valid number for longitude.");
			}
		}

		System.out.println("");

		// Search through residential buildings
		ResidentialBuilding resBuildingFound = null;
		for (ResidentialBuilding building : residentialBuildings) {
			Location loc = building.getAddress().getLocation();
			if (loc.getLatitude() == inputLatitude && loc.getLongitude() == inputLongitude) {
				resBuildingFound = building;
				break;
			}
		}

		// Search through commercial buildings
		CommercialBuilding comBuildingFound = null;
		for (CommercialBuilding building : commercialBuildings) {
			Location loc = building.getAddress().getLocation();
			if (loc.getLatitude() == inputLatitude && loc.getLongitude() == inputLongitude) {
				comBuildingFound = building;
				break;
			}
		}

        // Print building details if found, otherwise inform the user
		if (resBuildingFound != null) {
			System.out.println("Residential Building Found:");
			System.out.println("Name: " + resBuildingFound.getName());
			System.out.println("Eircode: " + resBuildingFound.getAddress().getEircode());
			System.out.println("");
		} else if (comBuildingFound != null) {
			System.out.println("Commercial Building Found:");
			System.out.println("Name: " + comBuildingFound.getName());
			System.out.println("Eircode: " + comBuildingFound.getAddress().getEircode());
			System.out.println("");
		} else {
			System.out.println("No building found at the given coordinates.");
			System.out.println("");
		}
	}

	public static void main(String[] args) {

	    // Create an ArrayList to store ResidentialBuilding objects
		ArrayList<ResidentialBuilding> residentialBuildings = new ArrayList<>();
	    // Create an ArrayList to store CommercialBuilding objects
		ArrayList<CommercialBuilding> commercialBuildings = new ArrayList<>();

	    // Define locations for residential and commercial buildings
		Location loc1 = new Location(53.33050635247851, -6.2792622866093994); // Griffith Halls of Residence
		Location loc2 = new Location(53.32037124222144, -6.2710343352839235); // Random
		Location loc3 = new Location(53.32157100826896, -6.284326733839282); // Random

		Location loc4 = new Location(53.3305402087566, -6.2784571288587365); // Griffith College
		Location loc5 = new Location(53.34471899061672, -6.240942473503397); // TikTok Office
		Location loc6 = new Location(53.341149247355354, -6.258857913364749); // Dolce Sicily

	    // Create addresses for the residential buildings and commercial buildings using the locations
		Address resAddr1 = new Address(loc1, "D08 HY60", "G145 S Circular Rd", "Dublin");
		Address resAddr2 = new Address(loc2, "D06 NX93", "15 Grosvenor Rd", "Dublin");
		Address resAddr3 = new Address(loc3, "D6W PK30", "Mount Argus Rd, Harold's Cross", "Dublin");

		Address comAddr1 = new Address(loc4, "D08 V04N", "S Circular Rd", "Dublin");
		Address comAddr2 = new Address(loc5, "D02 HD23", "63 Cardiff Ln, Grand Canal Dock", "Dublin");
		Address comAddr3 = new Address(loc6, "D02 V625", "20 Anne St S", "Dublin");

	    // Add buildings to the  list
		residentialBuildings.add(new ResidentialBuilding("Residential 1", resAddr1, 10));
		residentialBuildings.add(new ResidentialBuilding("Residential 2", resAddr2, 10));
		residentialBuildings.add(new ResidentialBuilding("Residential 3", resAddr3, 10));

		commercialBuildings
				.add(new CommercialBuilding("Griffith College", comAddr1, "08.30 - 21.00", "www.griffith.ie"));
		commercialBuildings.add(new CommercialBuilding("TikTok Office", comAddr2, "00.00 - 00.00", "www.tiktok.com"));
		commercialBuildings.add(new CommercialBuilding("Dolce Sicily", comAddr3, "08.30 - 21.00", "dolcesicily.ie"));

		menu(residentialBuildings, commercialBuildings);
	}
}