package com.codegnan.app.javaapp17.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainProgram5 {
	public static void main(String[] args) {
		Connection dbConnection = null;
		Statement dbStatement = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059", "root", "Tharun@18072004");
			dbStatement = dbConnection.createStatement();

			// INSERT A SINGLE ROW
			/*String sqlQuery = """
					INSERT INTO 
						employees(first_name, last_name)
					VALUES
						('CC', 'DD')
					""";*/
			
			// INSERT MULTIPLE ROWS THROUGH A SINGLE QUERY
			/*String sqlQuery = """
					INSERT INTO 
						employees(first_name, last_name)
					VALUES
						('EE', 'FF'),
						('GG', 'HH'),
						('II', 'JJ')
					""";
			
			int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery);
			if (numOfRowsAffected > 0) {
				System.out.println("Record inserted successfully.");
			}*/
			
			// INSERT MULTIPLE ROWS THROUGH MULTIPLE QUERIES
			String sqlQuery1 = """
					INSERT INTO 
						employees(first_name, last_name)
					VALUES
						('KK', 'LL')
					""";
			int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery1);
			if (numOfRowsAffected > 0) {
				System.out.println("Record 1 inserted successfully.");
			}
			
			String sqlQuery2 = """
					INSERT INTO 
						employees(first_name, last_name)
					VALUES
						('MM', 'NN')
					""";
			numOfRowsAffected = dbStatement.executeUpdate(sqlQuery2);
			if (numOfRowsAffected > 0) {
				System.out.println("Record 2 inserted successfully.");
			}
			
			String sqlQuery3 = """
					INSERT INTO 
						employees(first_name, last_name)
					VALUES
						('OO', 'PP')
					""";
			numOfRowsAffected = dbStatement.executeUpdate(sqlQuery3);
			if (numOfRowsAffected > 0) {
				System.out.println("Record 3 inserted successfully.");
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
