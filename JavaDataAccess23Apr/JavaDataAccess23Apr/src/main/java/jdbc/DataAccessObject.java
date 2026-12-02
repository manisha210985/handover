package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DataAccessObject {
	
	private ConnectionPool connPool;

	public DataAccessObject(ConnectionPool connPool) {
		super();
		this.connPool = connPool;
	}
	
	private static final String createTable = "CREATE TABLE address (id INTEGER, city VARCHAR(255), suburb VARCHAR(255), postcode VARCHAR(255), country VARCHAR(255))";
	
	//Creating a table
	public void createTable() {
		Connection conn = connPool.getConnection();
		try {
			Statement statement = conn.createStatement();
			statement.execute(createTable);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		connPool.returnConnection(conn);
		
}
	
	public void saveAddress(Address adr) {
		
		Connection conn = connPool.getConnection();
		
		try {
			PreparedStatement ps = conn.prepareStatement("INSERT INTO address VALUES(?,?,?,?,?)");
			ps.setInt(1, adr.getId());
			ps.setString(2, adr.getCity());
			ps.setString(3, adr.getSuburb());
			ps.setString(4, adr.getPostCode());
			ps.setString(5, adr.getCountry());
			
			ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public List<Address> getAll(){
		
		
		Connection conn = connPool.getConnection();
		try {
			System.out.println(conn.getMetaData().getDatabaseMajorVersion());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<Address> addrList = new ArrayList<>();
		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery("SELECT * FROM address");
			while(result.next()) {
				Address adr = new Address();
				adr.setId(result.getInt("id"));
				adr.setCity(result.getString("city"));
				addrList.add(adr);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		connPool.returnConnection(conn);
		
		return addrList;
		
	}
	
	public Address getById(int id) {
		Connection conn = connPool.getConnection();
		String query = "Select * from address where id = "+id;
		Address adr = new Address();
		try {
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(query);
			
			if(result.next()) {
				adr.setId(result.getInt("id"));
				adr.setCity(result.getString("city"));
			}else {
				throw new RuntimeException("No Address found with with id "+id);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		connPool.returnConnection(conn);
		return adr;
		
	} 



}
