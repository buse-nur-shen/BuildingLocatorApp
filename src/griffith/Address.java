package griffith;

//Buse Nur Shen - 3135928

//The Address class stores location, eircode, street name, and city/town information for a specific address.

public class Address {

	private Location location;
	private String eircode;
	private String streetName;
	private String city_town;

	public Address(Location location, String eircode, String streetName, String city_town) {
		this.location = location;
		this.eircode = eircode;
		this.streetName = streetName;
		this.city_town = city_town;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public String getEircode() {
		return eircode;
	}

	public void setEircode(String eircode) {
		this.eircode = eircode;
	}

	public String getStreetName() {
		return streetName;
	}

	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	public String getCity_town() {
		return city_town;
	}

	public void setCity_town(String city_town) {
		this.city_town = city_town;
	}

}
