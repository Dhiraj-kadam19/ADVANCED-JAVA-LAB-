package Servise.com;

public interface loginservise {
	String validateUser(String uname, String passwd);

	void closeMyConnection();
}
