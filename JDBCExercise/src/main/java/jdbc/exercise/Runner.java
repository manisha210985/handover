package jdbc.exercise;

public class Runner {

	public static void main(String[] args) {
		ConnectionPool connPool = new ConnectionPool(2);
		UsersDAO userDao = new UsersDAO(connPool);
		userDao.dropCreateTable();
		userDao.addUser(new User(1,"username1", "password1", "firstname1", "lastname1", "email1", "role1", "status1"));
		userDao.addUser(new User(2,"username2", "password2", "firstname2", "lastname2", "email2", "role2", "status2"));
		
		
		System.out.println(userDao.listUsers());
		System.out.println(userDao.getUser("username2"));
		userDao.removeUser("username1");

	}

}
