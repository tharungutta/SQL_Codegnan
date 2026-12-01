package com.codegnan.app.javaapp17.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram4 {
	public static void main(String[] args) {
		Connection dbConnection = null;
		Statement dbStatement = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059", "root", "Tharun@18072004");
			dbStatement = dbConnection.createStatement();
			
			String sqlQuery = """
					DELETE FROM
						employees
					WHERE
						employee_id = 9001
					""";
			
			int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery);
			if (numOfRowsAffected > 0) {
				System.out.println("Record deleted successfully.");
			} else {
				System.out.println("Record not deleted.");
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
