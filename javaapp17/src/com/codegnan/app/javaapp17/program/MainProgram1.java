package com.codegnan.app.javaapp17.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram1 {
	public static void main(String[] args) {
		Connection dbConnection = null;
		Statement dbStatement = null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059", "root", "Tharun@18072004");
			dbStatement = dbConnection.createStatement();
			
			//SELECT QUERY WHICH GENERATES ONLY ONE ROW(OPTIONAL)
//			String sqlQuery = """
//						SELECT
//							employee_id, first_name, last_name, parking_space_id
//						FROM
//							employees
//						WHERE
//							employee_id = 9001
//					""";
//			
//			dbResultSet = dbStatement.executeQuery(sqlQuery);
//			
//			if(dbResultSet.next()) {
//				System.out.println("Employee exists with the given ID.");
//				
//				int employeeId = dbResultSet.getInt(1);
//				String firstName = dbResultSet.getString(2);
//				String lastName = dbResultSet.getString(3);
//				int parkingSpaceId = dbResultSet.getInt(4);
//					
//				System.out.println("Employee ID: " + employeeId);
//				System.out.println("First Name: " + firstName);
//				System.out.println("Last Name: " + lastName);
//				System.out.println("Parking Space ID: " + parkingSpaceId);
//			} else {
//				System.out.println("No employee exists with the given ID.");
//			}
			
			//SELECT QUERY WHICH GENERATES ONLY ONE ROW(GUARANTEED)
			/*String sqlQuery = """
						SELECT
							employee_id, first_name, last_name, parking_space_id
						FROM
							employees
						WHERE
							employee_id = 9003
					""";
			
			dbResultSet = dbStatement.executeQuery(sqlQuery);
			
			dbResultSet.next();
			int employeeId = dbResultSet.getInt(1);
			String firstName = dbResultSet.getString(2);
			String lastName = dbResultSet.getString(3);
			int parkingSpaceId = dbResultSet.getInt(4);
				
			System.out.println("Employee ID: " + employeeId);
			System.out.println("First Name: " + firstName);
			System.out.println("Last Name: " + lastName);
			System.out.println("Parking Space ID: " + parkingSpaceId);*/

			//SELECT QUERY WHICH GENERATES MULTIPLE ROWS
			String sqlQuery = """
						SELECT
							employee_id, first_name, last_name, parking_space_id
						FROM
							employees
					""";
			
			dbResultSet = dbStatement.executeQuery(sqlQuery);
			
			while(dbResultSet.next()) {
				int employeeId = dbResultSet.getInt(1);
				String firstName = dbResultSet.getString(2);
				String lastName = dbResultSet.getString(3);
				int parkingSpaceId = dbResultSet.getInt(4);
				
				System.out.println("Employee ID: " + employeeId);
				System.out.println("First Name: " + firstName);
				System.out.println("Last Name: " + lastName);
				System.out.println("Parking Space ID: " + parkingSpaceId);
				System.out.println();
			}
		} catch (ClassNotFoundException exception) {
			exception.printStackTrace();
		} catch (SQLException exception) {
			exception.printStackTrace();
		} finally {
			try {
				if (dbResultSet != null) {
					dbResultSet.close();
				}
				
				if (dbStatement != null) {
					dbStatement.close();
				}
				
				if (dbConnection != null) {
					dbConnection.close();
				}
			} catch (SQLException exception) {
				exception.printStackTrace();
			}
		}
	}
}
