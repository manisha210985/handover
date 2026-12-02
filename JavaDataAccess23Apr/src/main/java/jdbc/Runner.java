package jdbc;

import java.util.ArrayList;
import java.util.List;

public class Runner {

	public static void main(String[] args) {
		ConnectionPool connPool = new ConnectionPool(50);

		DataAccessObject daoAddress = new DataAccessObject(connPool);
		
		//daoAddress.createTable();
		
//		Address adr1=new Address(2,"Sydney", "Barangaroo", "38to", "Aus");
//		daoAddress.saveAddress(adr1);
		
		List<Address> adrList = daoAddress.getAll();
		
		for(Address a:adrList) {
			System.out.println(a.getCity());
		}
		
		

	}

}
