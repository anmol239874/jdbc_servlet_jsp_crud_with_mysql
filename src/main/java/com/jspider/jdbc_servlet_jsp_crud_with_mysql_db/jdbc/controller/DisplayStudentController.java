package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import com.mysql.cj.jdbc.Driver;   // ⭐ IMPORTANT LINE

public class DisplayStudentController {
	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		
		
		
		// step 1 load/ register driver
		try {
			Driver driver= new Driver();
			DriverManager.registerDriver(driver);
		
			
			 
			//step 2 create connection
			
			String url = "jdbc:mysql://localhost:3306/jdbc-m17?serverTimezone=UTC&useSSL=false"; 
			String username= "root";
			String password = "root";
			connection = DriverManager.getConnection(url, username, password);
			//step 3 create statement to send sql to db
			statement =connection.createStatement();
			//step 4 execute query
			String displayStudentQuery = "select * from students";
			ResultSet resultSet = statement.executeQuery(displayStudentQuery);
			
			
			
			while(resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				String email = resultSet.getString("email");
				long phone = resultSet.getLong("phone");
				String password1 = resultSet.getString("password");
				Date date = resultSet.getDate("dob");
				LocalDate dob = date != null ? date.toLocalDate() : null;
				
				System.out.println("id : "+id);
				System.out.println("name : "+name);
				System.out.println("email : "+email);
				System.out.println("phone : "+phone);
				System.out.println("password : "+password1);
				System.out.println("dob : "+dob);
				System.out.println("----------------------------");
			}
	    
		}catch (SQLException e) {
		e.printStackTrace();
		
		}finally {
		if(statement!=null)
			try {
				statement.close();
			} catch (SQLException e)  {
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