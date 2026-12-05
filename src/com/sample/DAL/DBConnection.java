	package com.sample.DAL;
	
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	
	public class DBConnection {
		
		private final static String url="jdbc:mysql://localhost:3306/db1";
		private final static String userId="root";
		private final static String pwd="root";
		
		public static Connection getConnection() {
			try {
				Connection con = DriverManager.getConnection(url,userId,pwd);
				return con;
			}catch(SQLException e) {
				e.printStackTrace();
				return null;
			}
		}
	
	}
