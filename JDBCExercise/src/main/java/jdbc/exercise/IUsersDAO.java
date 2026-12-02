package jdbc.exercise;

import java.util.List;

public interface IUsersDAO {
	
	public void addUser (User user);
	public User getUser (String username);
	public void removeUser(String username);
	public void updateUser (User user);
	public List<User> listUsers();


}
