package com.codegnan.app.javaapp19.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MainProgram1 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	  System.out.printf("========================================\n");
	  System.out.printf("Welcome to E-Commerce Application\n ");
	  System.out.printf("\n========================================\n");

//	  
//	 System.out.printf("-------------- Customer details ------------\n ");
//	 System.out.print("Enter Customer ID: ");
//	 int customerId = sc.nextInt();
//	 System.out.print("Enter the First name: ");
//	 String firstName = sc.next();
//	 System.out.print("Enter the Last name: ");
//	 String lastName = sc.next();
//
//	 
//	 System.out.println();
	 System.out.printf("---------- Credentials Details------------\n");
//	 System.out.print("Enter Credential ID:");
//	 int credentialId = sc.nextInt();
	 System.out.print("Enter Username:");
	 String username = sc.next();
	 System.out.print("Enter the password:");
	 String password = sc.next();
	 
	 
	 
	 // SAVE THE DATA IN THE DATABASE
	 
	 Connection dbConnection = null;
		Statement dbStatement = null;
		ResultSet dbResultSet = null;
		  try {
			  Class.forName("com.mysql.cj.jdbc.Driver");
			  dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059","root","Tharun@18072004");			  
			  dbStatement = dbConnection.createStatement();
			  
//			  
//			  String sqlQuery1 = "INSERT INTO credentials(credential_id, username, password) ";
//	           sqlQuery1 += "VALUES (" + credentialId + ",' " + username + "', ' " + password + "')";
//	           
//			  
//	           int numOfRowsAffected = dbStatement.executeUpdate(sqlQuery1);
//	        
//	           if (numOfRowsAffected != 0) {
//	        	   String sqlQuery2 = "INSERT INTO customers(customer_id, first_name, last_name,credential_id ) ";
//		           sqlQuery2 += "VALUES (" + customerId + ",' " + firstName + "', ' " + lastName + "',"+credentialId+")";
//		           
//		          int  numOfRowsAffected1 = dbStatement.executeUpdate(sqlQuery2);
//		            if(numOfRowsAffected1 != 0 ) {
//		            	System.out.println("Congralutaions ! You have login successfull :)");
//		            }
//	           }
//			  
			    
			  
			  String sqlQuery = "SELECT first_name , last_name " ;
			    sqlQuery += "FROM customers AS `t1` " ;
			    sqlQuery += "INNER JOIN ";
			    sqlQuery += "credentials AS `t2` ON t1.crdential_id = t2.credentila_id ";
			    sqlQuery += "WHERE username =  '"+username +"' AND password = '"+ password +"'";
			    
			    dbResultSet = dbStatement.executeQuery(sqlQuery);
			    
			    if(dbResultSet.next()) {
			    	String FirstName = dbResultSet.getString(1);
			    	String LastName = dbResultSet.getString(2);
			    	System.out.println("Welcome" +FirstName+" "+LastName);
			    }else {
			    	System.out.println("Invalid access ! Please try again..!");
			    }
		  }catch(ClassNotFoundException exception) {
			  exception.printStackTrace();
		  }catch(SQLException exception) {
			 // System.out.println("Applogies ! You have encounterd a problem ..., Please try again..!");
			  exception.printStackTrace();
		  }finally {
			try {
				if(dbResultSet != null) {
					dbResultSet.close();
				}
				if(dbStatement != null) {
					dbStatement.close();
				}
				
				if(dbConnection != null) {
					dbConnection.close();
				}
			}catch(SQLException exception) {
				exception.printStackTrace();
			}
		}
}
}
