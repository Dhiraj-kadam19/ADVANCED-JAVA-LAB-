package dao.com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButil {

	static Connection conn;

	public static Connection getmyconnection() {
		if(conn==null) {
  		  try {
				DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
				String url="jdbc:mysql://localhost:3306/db?useSSL=false&allowPublicKeyRetrieval=true";
			   conn=DriverManager.getConnection(url,"root","root");
			  } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  }
  	  }
  	  return conn;
  	  
  }
  
  public static void closeMyConnection() {
  	try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
  
	}

  public static Connection getMyConnection() {
	// TODO Auto-generated method stub
	return null;
  }
	
}
