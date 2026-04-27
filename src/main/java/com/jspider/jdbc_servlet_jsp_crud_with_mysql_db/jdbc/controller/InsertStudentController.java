//package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class InsertStudentController {
//
//    public static void main(String[] args) {
//        // Database URL, username, and password
//        String dbName = "jdbc-m17"; // change DB name only if your DB is different
//        String url = "jdbc:mysql://localhost:3306/" + dbName + "?serverTimezone=UTC&useSSL=false";
//        String username = "root";
//        String password = "root";
//
//        try {
//            // Optional for modern JDBC drivers, but kept for clarity
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // Try connecting. If DB doesn't exist, create it and reconnect.
//            try (Connection connection = DriverManager.getConnection(url, username, password)) {
//                if (connection != null && !connection.isClosed()) {
//                    System.out.println("Successfully connected to the database: " + connection.getMetaData().getURL());
//                } else {
//                    System.out.println("Connected object is null or closed");
//                }
//            }
//        } catch (ClassNotFoundException e) {
//            System.err.println("JDBC Driver class not found. Make sure the MySQL connector dependency is available on the classpath.");
//            e.printStackTrace();
//        } catch (SQLException e) {
//            // If DB is unknown, try to create it (if server reachable)
//            String sqlState = e.getSQLState();
//            String message = e.getMessage();
//            System.err.println("Initial connection failed. SQLState=" + sqlState + ", message=" + message);
//
//            if (message != null && message.toLowerCase().contains("unknown database")) {
//                System.err.println("Database '" + dbName + "' not found. Attempting to create it...");
//                String serverUrl = "jdbc:mysql://localhost:3306/?serverTimezone=UTC&useSSL=false";
//                try (Connection adminConn = DriverManager.getConnection(serverUrl, username, password);
//                     Statement stmt = adminConn.createStatement()) {
//                    String createSql = "CREATE DATABASE IF NOT EXISTS `" + dbName + "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
//                    stmt.executeUpdate(createSql);
//                    System.out.println("Database '" + dbName + "' created or already existed. Reconnecting...");
//                    // Reconnect to the newly created DB
//                    String newUrl = "jdbc:mysql://localhost:3306/" + dbName + "?serverTimezone=UTC&useSSL=false";
//                    try (Connection connection = DriverManager.getConnection(newUrl, username, password)) {
//                        System.out.println("Successfully connected to the database after creation: " + connection.getMetaData().getURL());
//                    }
//                } catch (SQLException ex) {
//                    System.err.println("Failed to create or connect to database '" + dbName + "'. Cause: " + ex.getMessage());
//                    ex.printStackTrace();
//                }
//            } else {
//                System.err.println("Failed to connect to DB (" + url + ") with user '" + username + "'.\nCause: " + e.getMessage());
//                e.printStackTrace();
//            }
//        } finally {
//            // Try to clean up MySQL driver housekeeping thread to avoid lingering thread warnings when run via exec:java
//            try {
//                Class<?> cleanup = Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread");
//                try {
//                    cleanup.getMethod("checkedShutdown").invoke(null);
//                } catch (NoSuchMethodException ignore) {
//                    // older driver maybe
//                }
//            } catch (Throwable t) {
//                // ignore - cleanup is optional
//            }
//        }
//    }
//}

package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertStudentController {
	
	public static void main(String[] args) {
		Connection connection=null;
		Statement statement=null;
		try {
			//step-1 load/register driver software
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			 //step-2 create connection
			String url = "jdbc:mysql://localhost:3306/jdbc-m17";
			String username = "root";
			String password = "root";
			connection=DriverManager.getConnection(url, username, password);
			
			System.out.println(connection);
			
			//step 3 create statement  to sent  sql to db
			statement=connection.createStatement();
			String insertStudentQuery ="insert into students(id,name,email,phone,password,dob) values(102,'sohan','sohan@gmail.com',9673428968,'sohan123','2003-10-10')";
			
			//step 4 Execute query
			int a= statement.executeUpdate(insertStudentQuery);
			if(a!=0) {
				System.out.println("DATA INSERTED");
			}else {
				System.out.println("SOMETHING WENT WORNG");
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			if(statement!=null)
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			if(connection!=null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}
}
