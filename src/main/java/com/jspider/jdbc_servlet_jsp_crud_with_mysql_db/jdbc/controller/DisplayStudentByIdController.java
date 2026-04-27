package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

public class DisplayStudentByIdController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER STUDENT ID TO DISPLAY");
		int searchId = sc.nextInt();
		
		Connection connection = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String query = "select * from students where id = ?";
		try {
			connection = JdbcConnection.createConnection();
			ps = connection.prepareStatement(query);
			ps.setInt(1, searchId);
			rs = ps.executeQuery();
			if (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				long phone = rs.getLong("phone");
				String password = rs.getString("password");
				Date date = rs.getDate("dob");
				LocalDate dob = date != null ? date.toLocalDate() : null;
				System.out.println("id : " + id);
				System.out.println("name : " + name);
				System.out.println("email : " + email);
				System.out.println("phone : " + phone);
				System.out.println("password : " + password);
				System.out.println("dob : " + dob);
				///System.out.println("ID is "+id+"name  is "+name+"email is "+email+"phone is "+phone+"password is"+password+"dob is" +dob+"");
			} else {
				System.out.println("NO STUDENT FOUND WITH ID: " + searchId);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
			if (ps != null) try { ps.close(); } catch (SQLException e) { e.printStackTrace(); }
			if (connection != null) try { connection.close(); } catch (SQLException e) { e.printStackTrace(); }
			sc.close();
		}
	}

}