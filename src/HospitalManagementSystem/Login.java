package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {
	 public Connection con;
	  public Scanner scan;
	  
	  public Login(Connection con,Scanner scan) {
		  this.con=con;
		  this.scan=scan;
	  }
	  public boolean doctorLogin() throws SQLException {
	        System.out.println("Enter Doctor Username: ");
	        String uname = scan.nextLine();
	       
	        System.out.println("Enter Password: ");
	        String pass = scan.nextLine();

	        String query = "SELECT * FROM doctor_login WHERE username=? AND password=?";
	        PreparedStatement pst = con.prepareStatement(query);
	        pst.setString(1, uname);
	        pst.setString(2, pass);
	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	        	System.out.println();
	            System.out.println("Doctor Login Successful. Welcome " + uname + "!");
	            System.out.println();
	            return true;
	        } else {
	            System.out.println("Invalid Doctor Credentials.");
	            System.out.println();
	            return false;
	        }
	    }
	  
	  public boolean patientLogin() throws SQLException {
	        System.out.println("Enter Patient Username: ");
	        String uname = scan.nextLine();
	        System.out.println("Enter Password: ");
	        String pass = scan.nextLine();

	        String query = "SELECT * FROM patient_login WHERE username=? AND password=?";
	        PreparedStatement pst = con.prepareStatement(query);
	        pst.setString(1, uname);
	        pst.setString(2, pass);
	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	        	 System.out.println();
	            System.out.println("Patient Login Successful. Welcome " + uname + "!");
	            System.out.println();
	            return true;
	        } else {
	        	 System.out.println();
	            System.out.println("Invalid Patient Credentials.");
	            System.out.println();
	            return false;
	        }
	    }
}
