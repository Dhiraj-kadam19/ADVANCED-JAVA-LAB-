package statement.com;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;


public class TestConnection {

	public static void main(String[] args) {
		
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String url="jdbc:mysql://localhost:3306/db?useSSL=false&allowPublicKeyRetrieval=true";
				try {
					Connection conn=DriverManager.getConnection(url,"root","root");
					if(conn!=null) {
						System.out.println("connection done");
					}else {
						System.out.println("connection not done");
					}
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
		
		
	}

}
