package griffith;

//Buse Nur Shen - 3135928

//The CommercialBuilding class extends Building and adds specific attributes for commercial properties, including opening hours and a website URL.

public class CommercialBuilding extends Building {

	private String openingHours;
	private String websiteUrl;

	public CommercialBuilding(String name, Address address, String openingHours, String websiteUrl) {
		super(name, address);
		this.openingHours = openingHours;
		this.websiteUrl = websiteUrl;
	}

	public String getOpeningHours() {
		return openingHours;
	}

	public void setOpeningHours(String openingHours) {
		this.openingHours = openingHours;
	}

	public String getWebsiteUrl() {
		return websiteUrl;
	}

	public void setWebsiteUrl(String websiteUrl) {
		this.websiteUrl = websiteUrl;
	}

}
