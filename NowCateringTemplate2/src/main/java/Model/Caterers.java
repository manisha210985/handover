/**
 * 
 */
package Model;

import java.util.ArrayList;
import java.util.List;



/**
 * 
 */
public class Caterers {
	
	
	private int id;
	
	private String email;
	
	private String userName;
	
	private String password;
	
	private String createdTime; // can be a dynamic value taking the local time at the time of user registration

	
	private List<Meals> meals = new ArrayList();
	
	
	private List<Address> shippingAddresses= new ArrayList();
	

}
