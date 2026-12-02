package jdbc.exercise;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;




public class UsersDAO implements IUsersDAO{
	
	private ConnectionPool connPool;
	private static final String DROP_TABLE = "DROP TABLE user";
	private static final String CREATE_TABLE = "CREATE TABLE user (userid INTEGER PRIMARY KEY, username VARCHAR(255), password VARCHAR(255), firstname VARCHAR(255), lastname VARCHAR(255), email VARCHAR(255), role VARCHAR(255), status VARCHAR(255))";
	private static final String FIND_ALL = "SELECT * FROM user";
	
	public UsersDAO(ConnectionPool connPool) {
		super();
		this.connPool = connPool;
	}
	
	public void dropTable() {
		Connection conn = connPool.getConnection();
		try {
			java.sql.Statement statement = conn.createStatement();
			statement.execute(DROP_TABLE);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		connPool.returnConnection(conn);
	}
	
	public void createTable() {
		Connection conn = connPool.getConnection();
		try {
			java.sql.Statement statement = conn.createStatement();
			statement.execute(CREATE_TABLE);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		connPool.returnConnection(conn);

		
	}
	
	public void dropCreateTable() {
		this.dropTable();
		this.createTable();
	}

	@Override
	public void addUser(User user) {
		Connection conn = connPool.getConnection();
		//String insertUser = "INSERT INTO user VALUES (" + user.getUsername() + ", \"" + user.getPassword() + "\", " + user.getFirstName() + ")";
		try {
			CallableStatement statement = conn.prepareCall("{call ADD_USERS(?,?,?,?,?,?,?,?)}");
			statement.setInt(1, user.getUserid());
			statement.setString(2, user.getUsername());
			statement.setString(3, user.getPassword());
			statement.setString(4, user.getFirstName());
			statement.setString(5, user.getLastName());
			statement.setString(6, user.getEmail());
			statement.setString(7, user.getRole());
			statement.setString(8, user.getStatus());
			statement.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		connPool.returnConnection(conn);
		
	}
	
	@Override
	public void updateUser(User user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public User getUser(String username) {
		Connection conn = connPool.getConnection();
		String query = "SELECT * FROM user WHERE user.username = ?";
		User user = new User();
		try {
			PreparedStatement pst;
			pst = conn.prepareStatement(query);
			pst.setString(1, username);
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				//pull the user from the rs
				user.setEmail(rs.getString("email"));
				user.setFirstName(rs.getString("firstname"));
				user.setLastName(rs.getString("lastname"));
				user.setPassword(rs.getString("password"));
				user.setRole(rs.getString("role"));
				user.setStatus(rs.getString("status"));
				user.setUserid(rs.getInt("userid"));
				user.setUsername(rs.getString("username"));
			} else {
				throw new RuntimeException("User with username: " + username + " could not be found");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		connPool.returnConnection(conn);
		return user;
	}

	@Override
	public void removeUser(String username) {
		Connection conn = connPool.getConnection();
		String remove = "DELETE FROM user WHERE username = ?";
		try {
			PreparedStatement pst;
			pst=conn.prepareStatement(remove);
			pst.setString(1, username);
			pst.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		connPool.returnConnection(conn);
		
	}

	

	@Override
	public List<User> listUsers() {
		Connection conn = connPool.getConnection();
		List<User> users = new ArrayList<>();
		try {
			java.sql.Statement statement = conn.createStatement();
			ResultSet rs = statement.executeQuery(FIND_ALL);
			while (rs.next()) {
				//pull the user from the rs
				User user = new User();
				user.setUserid(rs.getInt("userid"));
				user.setUsername(rs.getString("username"));
				user.setEmail(rs.getString("email"));
				user.setFirstName(rs.getString("firstname"));
				user.setLastName(rs.getString("lastname"));
				user.setPassword(rs.getString("password"));
				user.setRole(rs.getString("role"));
				user.setStatus(rs.getString("status"));
				users.add(user);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		connPool.returnConnection(conn);
		return users;
	}

}
