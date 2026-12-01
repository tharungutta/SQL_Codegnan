package com.codegnan.app.javaapp16.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class MainProgram {
  public static void main(String[] args) {
	Connection dbConnection = null;
	Statement dbStatement = null;
	  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  System.out.println("DRIVER CLASS FOUND AND LOADED...");
		  
		  dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059","root","Tharun@18072004");
		  System.out.println("CONNECTION ESTABLISHED WITH DATABASE SERVER...");
		  
		  dbStatement = dbConnection.createStatement();
		  System.out.println("STATEMENT CREATED ON THE DATABASE CONNECTION.....");
	  }catch(ClassNotFoundException exception) {
		  exception.printStackTrace();
	  }catch(SQLException exception) {
		  exception.printStackTrace();
	  }finally {
		try {
			if(dbStatement != null) {
				dbStatement.close();
				System.out.println("STATEMENT CLOSED...");
			}
			
			if(dbConnection != null) {
				dbConnection.close();
				System.out.println("DATABASE CONNECTION CLOSED...");
			}
		}catch(SQLException exception) {
			exception.printStackTrace();
		}
	}
}
}
