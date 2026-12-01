package com.codegnan.app.javaapp19.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MainProgram2 {
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
		
		System.out.printf("========================");
		System.out.printf("\nWelcome to E-Commerce Application\n");
		System.out.printf("\n=========================\n");
		
		
//		
//		System.out.printf("--------Customer Details:----------\n");
//		System.out.print("Enter the Customer id:");
//		int customerId=sc.nextInt();
//		System.out.print("Enter the First Name:");
//		String firstName=sc.next();
//		System.out.print("Enter the last name:");
//		String lastName=sc.next();
//	
//		
//		System.out.println();
		System.out.printf("---Credential Details-----\n");
//		System.out.print("Enter Credential id:");
//		int credentialId=sc.nextInt();
		System.out.print("Enter Username:");
		String userName=sc.next();
		System.out.print("Enter password:");
		String password=sc.next();
		
		
		
		//Save the data in the database
		
		Connection dbConnection=null;
		Statement dbStatement= null;
		ResultSet dbResultSet = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConnection=DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059","root","Tharun@18072004");
	
			dbStatement=dbConnection.createStatement();
		
//			
//			String sqlQuery1="INSERT INTO credentials(credential_id,username,password)";
//          sqlQuery1+=" VALUES("+credentialId+",'"+userName+"','"+password+"')";
//          
//			
//			int numOfRowsAffected=dbStatement.executeUpdate(sqlQuery1);
//			if(numOfRowsAffected>0) {
//
//				String sqlQuery2="INSERT INTO customers(customer_id,first_name,last_name,credential_id)";
//	            sqlQuery2+=" VALUES("+customerId+",'"+firstName+"','"+lastName+"',"+credentialId+")";
//	           
//					    numOfRowsAffected=dbStatement.executeUpdate(sqlQuery2);
//						if(numOfRowsAffected>0) {
//							System.out.println("Congragulations!!!You have successfully registered:)");
//				
//			}
//				
//			}
			
			String sqlQuery="SELECT first_name, last_name ";
			sqlQuery+="FROM customers AS `t1` ";
			sqlQuery+="INNER JOIN ";
			sqlQuery+="credentials AS `t2` ON t1.credential_id=t2.credential_id ";
			sqlQuery+="WHERE username = '"+userName+"' AND password = '"+password+"'";
			
			dbResultSet=dbStatement.executeQuery(sqlQuery);
			if(dbResultSet.next()) {
				String firstName=dbResultSet.getString(1);
				String lastName=dbResultSet.getString(2);
				System.out.println("welcome " +firstName+" "+lastName);
			}
			else {
				System.out.println("Invalid Access.please try again..");
			}
				   
			
		}catch(ClassNotFoundException exception){
			exception.printStackTrace();
		}catch (SQLException exception) {
			System.out.println( "Apolodies!!!You have encountered Issue on registered:(");
		}
		finally {
			try {
				
				if(dbStatement !=null) {
					dbStatement.close();
	
				}
				if(dbConnection !=null) {
					dbConnection.close();
					
				}
			}catch (SQLException exception) {
				exception.printStackTrace();
				
			}
		}
}
}
