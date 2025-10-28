package com.nirmal.project1.dbConnectionManager;

import java.sql.Connection;

public class ConnectionManager {

	public static final ThreadLocal<Connection> connectionHolder=new ThreadLocal<>();
	
	public static void setConnection(Connection conn) {
		connectionHolder.set(conn);
	}
	
	public static Connection getConnection() {
		return connectionHolder.get();
	}
	
	public static void removeConnection() {
		connectionHolder.remove();
	}
}
