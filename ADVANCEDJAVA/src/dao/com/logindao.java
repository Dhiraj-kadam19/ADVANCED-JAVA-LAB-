package dao.com;

public interface logindao {
	String authenticateUser(String uname, String passwd);

	void closeMyConnection();

}
