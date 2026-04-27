package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection; 
import java.sql.PreparedStatement; 
import java.sql.SQLException; 
import java.util.Scanner; 

public class UpdateStudentId {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER CURRENT STUDENT ID");
		int currentId = sc.nextInt();
		System.out.println("ENTER NEW STUDENT ID");
		int newId = sc.nextInt();
		
		if (currentId == newId) {
			System.out.println("Current ID and new ID are the same. Nothing to update.");
			sc.close();
			return;
		}
		
		Connection connection = JdbcConnection.createConnection();
		PreparedStatement ps = null;
		String updateQuery = "UPDATE students SET id = ? WHERE id = ?";
		try {
			ps = connection.prepareStatement(updateQuery);
			ps.setInt(1, newId);
			ps.setInt(2, currentId);
			int rows = ps.executeUpdate();
			if (rows != 0) {
				System.out.println("ID updated successfully.");
			} else {
				System.out.println("No student found with id: " + currentId);
			}
		} catch (SQLException e) {
			// Handle common case: duplicate primary key
			String sqlState = e.getSQLState();
			int errorCode = e.getErrorCode();
			if (sqlState != null && (sqlState.equals("23000") || sqlState.startsWith("23"))) {
				System.out.println("Failed to update: the new ID " + newId + " may already exist (constraint violation).");
			} else {
				e.printStackTrace();
			}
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
