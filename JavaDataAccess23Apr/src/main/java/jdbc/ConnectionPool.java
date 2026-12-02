package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
	
	private static final String url="jdbc:mysql://localhost:3306/jdbc23apr";
	private static final String username="root";
	private static final String password="mysql";
	
	//setup a connection pool to lend connections
	private List<Connection> freeConnections = new ArrayList<Connection>();
	private List<Connection> usedConnections = new ArrayList<Connection>();


	public ConnectionPool(int maxConnections) {
		
		for(int i=0; i<maxConnections; i++) {
			try {
				freeConnections.add(DriverManager.getConnection(url, username, password));
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public Connection getConnection() {
		//check if no more connections currently available and throw a runtime exception
		if(freeConnections.size()==0) {
			throw new RuntimeException("No More Connections are available");
		}
		
		//connections available logic - a new connection object should be returned after housekeeping
		Connection conn = freeConnections.remove(0);
		usedConnections.add(conn);
		return conn;
		
	}

	//logic if a connection has to be returned to the pool
	public void returnConnection(Connection conn) {
		
		freeConnections.add(conn);
		usedConnections.remove(conn);
	}

	//logic if all connections have to be closed
	public void closeAllConnections() {
		for(Connection connection : freeConnections) {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		for(Connection connection: usedConnections) {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}


}
