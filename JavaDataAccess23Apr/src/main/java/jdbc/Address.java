/**
 * 
 */
package jdbc;

import java.util.List;


/**
 * 
 */
public class Address {
	
	
	private int id;
	
	private String city;
	
	private String suburb;
	
	private String postCode;
	
	private String country;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getSuburb() {
		return suburb;
	}

	public void setSuburb(String suburb) {
		this.suburb = suburb;
	}

	public String getPostCode() {
		return postCode;
	}

	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Address(int id, String city, String suburb, String postCode, String country) {
		super();
		this.id = id;
		this.city = city;
		this.suburb = suburb;
		this.postCode = postCode;
		this.country = country;
	}

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Address [id=" + id + ", city=" + city + ", suburb=" + suburb + ", postCode=" + postCode + ", country="
				+ country + "]";
	}
	
	
	//private List<Caterers> caterersShippingToThisAddress;
	
	

}
