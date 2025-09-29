package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Billing {
	public Connection con;
	  public Scanner scan;
	  
	  public Billing(Connection con,Scanner scan) {
		  this.con=con;
		  this.scan=scan;
	  }
	  public void addBill(int patientId, int doctorId, int appointmentId, double amount) throws SQLException {
		    String query = "INSERT INTO billing(patient_id, doctor_id, appointment_id, amount, billing_date) VALUES(?,?,?,?,CURDATE())";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setInt(1, patientId);
		    pst.setInt(2, doctorId);
		    pst.setInt(3, appointmentId);
		    pst.setDouble(4, amount);
		    int rows = pst.executeUpdate();
		    if(rows > 0) {
		    	System.out.println("Bill added successfully!");
		    }
		    else { 
		    	System.out.println("Failed to add bill!");
		    }
		    
		}
	  
	  
	  public void viewAllBills() throws SQLException {
		  String query = "SELECT * FROM billing";
		    PreparedStatement pst = con.prepareStatement(query);
		    ResultSet rs = pst.executeQuery();
			   System.out.println("Bills:");
			   System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
			   System.out.println("| Bill_ID | Patient_ID | Doctor_ID | Appointment_ID | Amount  | Billing_Date |");
			   System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
			   while(rs.next()) {
				    int bill_id=rs.getInt(1);
				    int pat_id=rs.getInt(2);
				    int doc_id=rs.getInt(3);
				    int app_id=rs.getInt(4);
				    double amount= rs.getDouble(5);
				    String bill_date= rs.getString(6);
				    System.out.printf("| %-7s | %-10s | %-9s | %-14s | %-7s | %-12s |\n", bill_id,pat_id,doc_id,app_id,amount,bill_date);
				    System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
				    
				    
			   }
	  }
			   
			   
		   
		  
	  
	  
	  
		    
		   
		    
	  
	  public void updateBill(int billId, double newAmount) throws SQLException {
		    String query = "UPDATE billing SET amount=? WHERE bill_id=?";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setDouble(1, newAmount);
		    pst.setInt(2, billId);
		    int rows = pst.executeUpdate();
		    if(rows > 0) {
		    	System.out.println("Bill updated successfully!");
		    }
		    else {
		    	System.out.println("No such bill found!");
		    }
		}
		
		public void deleteBill(int billId) throws SQLException {
		    String query = "DELETE FROM billing WHERE bill_id=?";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setInt(1, billId);
		    int rows = pst.executeUpdate();
		    if(rows > 0) {
		    	System.out.println("Bill deleted successfully!");
		    }
		    else {
		    	System.out.println("No such bill found!");
		    }
		}
		
		 
		
		
		public void viewPatientBills(int patientId) throws SQLException {
		    String query = "SELECT * FROM billing WHERE patient_id=?";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setInt(1, patientId);
		    ResultSet rs = pst.executeQuery();
		    	   System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
				   System.out.println("| Bill_ID | Patient_ID | Doctor_ID | Appointment_ID | Amount  | Billing_Date |");
				   System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
			   while(rs.next()) {
				    int bill_id=rs.getInt(1);
				    int pat_id=rs.getInt(2);
				    int doc_id=rs.getInt(3);
				    int app_id=rs.getInt(4);
				    double amount= rs.getDouble(5);
				    Date bill_date= rs.getDate("billing_date");
				    System.out.printf("| %-7s | %-10s | %-9s | %-14s | %-7s | %-12s |\n", bill_id,pat_id,doc_id,app_id,amount,bill_date);
				    System.out.println("+---------+------------+-----------+----------------+---------+--------------+");
		}

}
}
