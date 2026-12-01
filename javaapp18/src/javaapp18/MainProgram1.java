package javaapp18;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MainProgram1 {
  public static void main(String[] args) {
	  
	  
	  
	  Scanner sc = new Scanner(System.in);
	  System.out.printf("========================================");
	  System.out.printf("\nWelcome to passport management System");
	  System.out.printf("\n========================================\n");

	 System.out.printf("-------------- apllicant details ------------\n ");
	 System.out.print("Enter Person ID: ");
	 int personId = sc.nextInt();
	 System.out.print("Enter the First name: ");
	 String firstName = sc.next();
	 System.out.print("Enter the middle name: ");
	 String middleName = sc.next();
	 System.out.print("Enter the Last name: ");
	 String lastName = sc.next();
	 System.out.print("Enter the gender:");
	 String gender = sc.next();
	 System.out.print("Enter the date of birth:");
	 String dateofBirth = sc.next();
	 
	 System.out.println();
	 System.out.printf("---------- Passport Details------------\n");
	 System.out.print("Enter passport ID:");
	 int passportId = sc.nextInt();
	 System.out.print("Enter passport Number:");
	 String passportNumber = sc.next();
	 System.out.print("Enter the passport type:");
	 String passportType = sc.next();
	 System.out.print("Enter the date of issue:");
	 String dateOfIssue = sc.next();
	 System.out.print("Date of Expiry :");
	 String dateOfExpiry = sc.next();
	 
	 
	 // SAVE THE DATA IN THE DATABASE
	 
	 Connection dbConnection = null;
		Statement dbStatement = null;
		  try {
			  Class.forName("com.mysql.cj.jdbc.Driver");
			  dbConnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_jfs_hyd_059","root","Tharun@18072004");			  
			  dbStatement = dbConnection.createStatement();
			  
//			  String sqlQuery1 = """
//			  		INSERT INTO persons(person_id, first_name,middle_name, last_name, gender, date_of_birth) 
//                    VALUES (101,'Akash', 'Singh','Chauhan','M','1989-10-22')
//			  		""";
			  
//			  String sqlQuery1 = """
//				  		INSERT INTO persons(person_id, first_name,middle_name, last_name, gender, date_of_birth) 
//	                    VALUES (personId,'firstName', 'middleName','lastName','gender','dateofBirth')
//				  		""";
			  
			  String sqlQuery1 = "INSERT INTO persons(person_id, first_name,middle_name, last_name, gender, date_of_birth) ";
	           sqlQuery1 += "VALUES (" + personId + ",' " + firstName + "', ' " + middleName + "',' " + lastName + "','" + gender + "',' " + dateofBirth + "')";
	           
//	           String sqlQuery2 = "INSERT INTO  passports(passport_id, passport_number,date_of_issue, date_of_expiry, type, person_id) ";
//	           sqlQuery2 += "VALUES ("+passportId +", '"+passportNumber +" , '"+dateOfIssue+", '"+dateOfExpiry+ ", '"+passportType+", '"+personId+" ')";
	           
	           String sqlQuery2 = "INSERT INTO passports " + "(passport_id, passport_number, date_of_issue, date_of_expiry, type, person_id) ";

	        		sqlQuery2 += "VALUES (" + passportId + ", '" + passportNumber + "', '" +dateOfIssue + "', '" + dateOfExpiry + "', '" + passportType + "', " +personId + ")";
			  
			  
	           int numOfRowsAffected1 = dbStatement.executeUpdate(sqlQuery1);
	           int numOfRowsAffected2 = dbStatement.executeUpdate(sqlQuery2);

	           if (numOfRowsAffected1 > 0 && numOfRowsAffected2 > 0) {
	               System.out.println("Applicant data saved successfully!");
	           }
		  }catch(ClassNotFoundException exception) {
			  exception.printStackTrace();
		  }catch(SQLException exception) {
			  exception.printStackTrace();
		  }finally {
			try {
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
