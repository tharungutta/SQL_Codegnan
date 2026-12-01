package com.codegnan.app.javaapp17.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram2 {
	public static void main(String[] args) {
		Connection dbConnection = null;
		Statement dbStatement = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059", "root", "Tharun@18072004");
			dbStatement = dbConnection.createStatement();
			
//			String sqlQuery = """
//					INSERT INTO 
//						employees(first_name, last_name)
//					VALUES
//						('AA', 'BB')
//					""";
			
			String sqlQuery = """
					INSERT INTO 
						employees(first_name)
					VALUES
						('CC')
					""";
			
			int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery);
			if (numOfRowsAffected > 0) {
				System.out.println("Record inserted successfully.");
			}
		} catch (ClassNotFoundException exception) {
			exception.printStackTrace();
		} catch (SQLException exception) {
			exception.printStackTrace();
		} finally {
			try {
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
