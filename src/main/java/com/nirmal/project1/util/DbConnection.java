package com.nirmal.project1.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	
	private static final String URL="jdbc:mysql://localhost:3306/students";
	private static final String USER="root";
	private static final String PASSWORD="Nirmal#04092003";
	
	public static Connection getConnection() throws SQLException{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(URL,USER,PASSWORD);
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
			throw new SQLException("SQL Driver not found",e);
		}
	}

}
