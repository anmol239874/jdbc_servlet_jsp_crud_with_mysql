package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteStudentByIdController {
	 public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("ENTER STUDENT ID TO DELETE");
		 int id = sc.nextInt();
		 
		 Connection connection = null;
		 PreparedStatement ps = null;
		 String deleteQuery = "delete from students where id = ?";
		 try {
			 connection = JdbcConnection.createConnection();
			 ps = connection.prepareStatement(deleteQuery);
			 ps.setInt(1, id);
			 int rows = ps.executeUpdate();
			 String msg = rows != 0 ? "RECORD DELETED" : "NO RECORD FOUND WITH GIVEN ID";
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