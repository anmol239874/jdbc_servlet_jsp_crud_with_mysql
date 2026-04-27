package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertStudentByPreparedController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("ENTER THE STUDENT ID"); 
		int id = sc.nextInt();
		
		System.out.println("ENTER THE STUDENT NAME");
		String name = sc.next();
		
		System.out.println("ENTER THE STUDENT EMAIL");
		String email = sc.next();
		
		System.out.println("ENTER THE STUDENT PHONE");
		long phone = sc.nextLong();
		
		System.out.println("ENTER THE STUDENT PASSWORD");
		String password = sc.next();
		
		System.out.println("ENTER THE STUDENT DOB (YYYY-MM-DD)");
		String dob = sc.next();
		
		Connection connection = JdbcConnection.createConnection();
		PreparedStatement ps = null;
		String insertStudentQuery = "insert into students (id , name , email , phone , password , dob) values(?,?,?,?,?,?)";
		try {
			ps = connection.prepareStatement(insertStudentQuery);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setLong(4, phone);
			ps.setString(5, password);
			ps.setString(6, dob);
			
			int a = ps.executeUpdate();
			String msg = a != 0 ? "DATA INSERTED" : "SOMETHING WENT WRONG";
			System.out.println(msg);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (ps != null) {
				try { ps.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			if (connection != null) {
				try { connection.close(); } catch (SQLException e) { e.printStackTrace(); }
			}
			sc.close();
		}
	}
}
