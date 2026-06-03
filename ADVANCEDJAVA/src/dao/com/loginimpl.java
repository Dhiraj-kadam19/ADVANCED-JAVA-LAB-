package dao.com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class loginimpl implements logindao{
	static Connection conn;
	static {
		conn=DButil.getMyConnection();

}public String authenticateUser1(String uname, String passwd) {
	try {
		PreparedStatement pst=conn.prepareStatement("select * from myuser where uname=? and passwd=?");
		pst.setString(1, uname);
		pst.setString(2, passwd);
		ResultSet rs=pst.executeQuery();
		if(rs.next()) {
			return rs.getString(3);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return null;
}
@Override
public String authenticateUser(String uname, String passwd) {
	// TODO Auto-generated method stub
	return null;
}
@Override
public void closeMyConnection() {
	// TODO Auto-generated method stub
	
}
}