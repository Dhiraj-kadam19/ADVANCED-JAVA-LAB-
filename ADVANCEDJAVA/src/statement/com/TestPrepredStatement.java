package statement.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestPrepredStatement {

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
					//step 3 create statement
				    PreparedStatement pst=conn.prepareStatement("select * from dept");
			        //step 4 execute query
				    ResultSet rs=pst.executeQuery();
					
				    while(rs.next()) {
				    	System.out.println("deptno : "+ rs.getInt(1));
				    	System.out.println("dName  : "+ rs.getString(2));
				    	System.out.println("loc : "+ rs.getString(3));
				    	System.out.println("pwd : "+ rs.getString(4));
				    	String date=rs.getString(5);
				    	DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy");
				    	
				    	LocalDate ldt=LocalDate.parse(date,dtf);
				    	System.out.println("STARTEDON : "+ ldt);
				    }
				    
				    //to insert data
				    int deptno=23;
				    String dname="yyy";
				    String loc="hariyana";
				    String pwd="4567.89";
				    LocalDate ldt=LocalDate.now();
				    PreparedStatement pst1=conn.prepareStatement("insert into dept values(?,?,?,?,?)");
				    pst1.setInt(1, deptno);
				    pst1.setString(2, dname);
				    pst1.setString(3, loc);
				    pst1.setString(4, pwd);
				  //java.sql.Date dt=LocalDate.
				    pst1.setDate(5, null);
				    int n= pst1.executeUpdate();
					
					
					
					if(n!=0) {
						System.out.println("insertion donr");
					}else {
						System.out.println("insertion  not done");
					}
					conn.close();
				 } catch (SQLException e) {	
					e.printStackTrace();
				}
		
		
		
	}
}


