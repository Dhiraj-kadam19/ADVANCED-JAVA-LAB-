package com.demo.dao;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.sun.net.httpserver.Request;

public class DBUtil {
	static Connection conn;
	
	public static Connection getMyConnection() {
		
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			String url = "jdbc:mysql://localhost:3306/db?useSSL=false&allowPublicKeyRetrieval=true";
			conn = DriverManager.getConnection(url, "root", "root");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	return conn;
	 
}

