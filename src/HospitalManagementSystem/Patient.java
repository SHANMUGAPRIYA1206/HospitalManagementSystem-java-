package  HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
		
	  private Connection con;
	  private Scanner scan;
	  
	  public Patient(Connection con,Scanner scan) {
		  this.con=con;
		  this.scan=scan;
	  }
	  public void viewAppointment() {
		  String query="select * from appointments";
		   try {
			   PreparedStatement pst=con.prepareStatement(query);
			   
			   ResultSet rs=pst.executeQuery();
			   System.out.println("Appoinments details:");
			   System.out.println("+----------------+------------+-----------+------------------+");
			   System.out.println("| Appointment_id | Patient_id | Doctor_id | Appointment_date | ");
			   System.out.println("+----------------+------------+-----------+------------------+");
			   while(rs.next()) {
				    int app_id=rs.getInt(1);
				    int Patient_id=rs.getInt(2);
				    int Doctor_id=rs.getInt(3);
				    String app_date=rs.getString(4);
				    		
				    System.out.printf("| %-14s | %-10s | %-9s | %-16s |\n",app_id,Patient_id,Doctor_id,app_date);
				    System.out.println("+----------------+------------+-----------+------------------+");
				    
			   }
		   }
		   catch(SQLException e) {
			   e.printStackTrace();
		  }
		   
	  }
		  
	  public void cancelAppointment(String date,int id) throws SQLException {
		  String query ="delete from appointments where appointment_id =? and  appointment_date =?";
		  PreparedStatement pst = con.prepareStatement(query);
		    pst.setString(2,date);
		    pst.setInt(1,id);

		  int count=pst.executeUpdate(); //execute delete returns no of rows affected here it affects 1
		  if(count>=1){
		  System.out.println("Appointment cancel on"+ date);
		  }
		  else {
			  System.out.println("---Appointment is not cancel Check whether have you entered Correct Date or Id or Not---");
		  }
		 
		  
	  }
	  
		
	  public void  addPatient() {
		 
		  System.out.println("Enter Patient Name:");
		  String name = scan.nextLine();  
		  System.out.println("Enter Patient Age:");
		  int age = scan.nextInt();     
		  scan.nextLine();    
		  System.out.println("Enter Patient Gender:");
		  String Gender=scan.next();
		  System.out.println("Enter Patient Phone no:");
		  long phone=scan.nextLong();
		  scan.nextLine(); 
		  System.out.println("Enter address:");
		  String address=scan.nextLine();
		  try {
			  String query="Insert into patients(name,age,gender,phone,address) values(?,?,?,?,?)";
			  PreparedStatement pst=con.prepareStatement(query);
			  pst.setString(1,name);
			  pst.setInt(2, age);
			  pst.setString(3, Gender);
			  pst.setLong(4, phone);
			  pst.setString(5, address);
			  int affectedRows=pst.executeUpdate();
			  if(affectedRows>0) {
				  	System.out.println("--Patient Addded Successfully--");
			  }
			  else {
				  System.out.println("--Failed to Add patients--");
			  }
				  
		  }  
		  catch(SQLException e) {
			   e.printStackTrace();
		  }
			  
		  }
		  
	  public  void  viewPatients() {
		   String query="select * from patients";
		   try {
			   PreparedStatement pst=con.prepareStatement(query);
			   
			   ResultSet rs=pst.executeQuery();
			   System.out.println("Patients:");
			   System.out.println("+------------+---------+-------+--------+--------------+---------+");
			   System.out.println("| Patient_ID |   Name  |  Age  | Gender |    Phone     | Address |  ");
			   System.out.println("+------------+---------+-------+--------+--------------+---------+");
			   while(rs.next()) {
				    int id=rs.getInt(1);
				    String name=rs.getString(2);
				    int age=rs.getInt(3);
				    String Gender=rs.getString(4);
				    long phone=rs.getLong(5);
				    String address=rs.getString(6);
				    System.out.printf("|%-12s|%-9s|%-7s|%-8s|%-14s|%-9s|\n",id,name,age,Gender,phone,address);
				    System.out.println("+------------+---------+-------+--------+--------------+---------+");
				    
			   }
		   }
		   catch(SQLException e) {
			   e.printStackTrace();
		  }
		   
	  }
	  
	  public boolean getPatientById(int id) {
		    String query = "SELECT * FROM patients WHERE patient_id = ?";
		    try {
		        PreparedStatement pst = con.prepareStatement(query);
		        pst.setInt(1, id);
		        ResultSet rs = pst.executeQuery();
		        System.out.println("Patient Found");
		        System.out.println("Patient In this ID:"+" "+id);
		        
				   System.out.println("+------------+---------+-------+--------+--------------+---------+");
				   System.out.println("| Patient_ID |   Name  |  Age  | Gender |    Phone     | Address |  ");
				   System.out.println("+------------+---------+-------+--------+--------------+---------+");

		        if (rs.next()) {
		            
		            int id1=rs.getInt(1);
				    String name=rs.getString(2);
				    int age=rs.getInt(3);
				    String Gender=rs.getString(4);
				    long phone=rs.getLong(5);
				    String address=rs.getString(6);
		              System.out.printf("|%-12s|%-9s|%-7s|%-8s|%-14s|%-9s|\n",id1,name,age,Gender,phone,address);
					    System.out.println("+------------+---------+-------+--------+--------------+---------+");
					    return true;
		        } else {
		            System.out.println("No patient found with ID " + id);
		            return false;
		        }
		   
		    }
		    catch (SQLException e) {
		        e.printStackTrace();
		    }
			return false;
		}
	  
	  public void updatePatient(int id, String name, int age, long phone, String address) throws SQLException {
		  String query = "UPDATE patients SET name=?,age=?, phone=?, address=? WHERE patient_id=?";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setString(1,name);
		    pst.setInt(2, age);
		    pst.setLong(3, phone);
		    pst.setString(4, address);
		    pst.setInt(5, id);

		  int count=pst.executeUpdate();
		  if(count>=1){
		  System.out.println("Patient details updated");
		  }
		  else {
			  System.out.println("Patient with this id doesnot not exists");
		  }
		  
		  
		  
	  }
	 /* public void deletePatients(String name,int id) throws SQLException {
		  String query ="delete from patients where patient_id=? and name=?";
		  PreparedStatement pst = con.prepareStatement(query);
		    pst.setString(2,name);
		    pst.setInt(1,id);

		  int count=pst.executeUpdate();
		  if(count>=1){
		  System.out.println("Patient deleted from DB");
		  }
		  else {
			  System.out.println("Patient with this ID and Name does not exists");
		  }
		 
		  
	  }*/
	  public void updatePatient() {
		// TODO Auto-generated method stub
		
	  }
	  }
			 
