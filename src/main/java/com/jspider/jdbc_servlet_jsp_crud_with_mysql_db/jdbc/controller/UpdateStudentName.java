package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateStudentName {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER STUDENT ID TO UPDATE");
		int id = sc.nextInt();
		System.out.println("ENTER NEW NAME");
		String newName = sc.next();
		
		Connection connection = JdbcConnection.createConnection();
		PreparedStatement ps = null;
		String updateStudentNameQuery = "update students set name = ? where id = ?";
		try {
			ps = connection.prepareStatement(updateStudentNameQuery);
			ps.setString(1, newName);
			ps.setInt(2, id);
			int rowsAffected = ps.executeUpdate(); 
			String msg= rowsAffected!=0?"DATA UPDATED":"SOMETHING WENT WRONG"; 
			System.out.println(msg);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (ps != null)
				try {
					ps.close();
					} catch (SQLException e) {
						e.printStackTrace();
						}
			if (connection != null)
				try { 
					connection.close();
					} catch (SQLException e) {
						e.printStackTrace();
						}
			sc.close();
		}
	}

}