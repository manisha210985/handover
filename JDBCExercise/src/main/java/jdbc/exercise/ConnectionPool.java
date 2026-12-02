package jdbc.exercise;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	private static final String username="root";
	private static final String password="mysql";
	private static final String url="jdbc:mysql://localhost:3306/trading_platform21";
	
	private List<Connection> freeConnections= new ArrayList<Connection>();
	private List<Connection> usedConnections = new ArrayList<Connection>();
	
	public ConnectionPool(int maxConnections) {
		try {
		for(int i=0; i<maxConnections; i++) {
			
				freeConnections.add(DriverManager.getConnection(url, username, password));
			} 
		}catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
	public Connection getConnection() {
		if (freeConnections.size()==0) {
			throw new RuntimeException("No more connections Available");
		}
		Connection conn = freeConnections.remove(0);
		usedConnections.add(conn);
		return conn;
	}
	
	public void returnConnection(Connection conn) {
		freeConnections.add(conn);
		usedConnections.remove(conn);
	}
	
	public void closeAll() {
		for (Connection connection : freeConnections) {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		for (Connection connection : usedConnections) {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
