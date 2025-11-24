package griffith;

//Buse Nur Shen - 3135928

//The ResidentialBuilding class extends Building and includes an additional attribute for the building number specific to residential properties.

public class ResidentialBuilding extends Building {

	private int buildingNumber;

	public ResidentialBuilding(String name, Address address, int buildingNumber) {
		super(name, address);
		this.buildingNumber = buildingNumber;
	}

	public ResidentialBuilding(Address address, int buildingNumber) {
		super("", address);
		this.buildingNumber = buildingNumber;
	}

	public int getBuildingNumber() {
		return buildingNumber;
	}

	public void setBuildingNumber(int buildingNumber) {
		this.buildingNumber = buildingNumber;
	}

}
