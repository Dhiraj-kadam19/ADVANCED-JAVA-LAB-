package statement.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class TestCreateStatement {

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
			
			
             Statement st=conn.createStatement();
			
			//step 4 execute the statement
			 ResultSet rs=st.executeQuery("select * from dept");
			 while(rs.next()) {
					System.out.println("deptno : "+rs.getInt(1));
					System.out.println("dName  : "+rs.getString(2));
					System.out.println("loc : "+rs.getString(3));
					System.out.println("pwd  : "+rs.getString(4));
					//to covert java sql date into LocalDate
					java.sql.Date dt=rs.getDate(5);
					LocalDate ldt=dt.toLocalDate();
					System.out.println("STARTEDON : "+ldt.toString());
					System.out.println("----------------------------");
			 }
					//to insert data
					int deptno=88;
					String dname="xxxx";
					String loc="pune";
					String pwd="12456";
					LocalDate dt1=LocalDate.now();
					String query="insert into dept values("+deptno+",'"+dname+"',"+loc+","+pwd+",'"+dt1.toString()+"')";
					System.out.println(query);
					int n=st.executeUpdate(query);
					if(n>0) {
						System.out.println("insertion done");
					}else {
						System.out.println("insertion not done");
					}
					
				
			
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



}
}
