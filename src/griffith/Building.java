package griffith;

//Buse Nur Shen - 3135928

//The Building class represents a general building with a name and address.

public class Building {

	private String name;
	private Address address;

	public Building(String name, Address address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

}
