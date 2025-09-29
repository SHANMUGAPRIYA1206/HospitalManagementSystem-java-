package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {
	
	
	  private Connection con;
	  private Scanner scan;
	  
	  public Doctors(Connection con,Scanner scan) {
		  this.con=con;
		  this.scan=scan;
	  }
	
	  public void  addDoctors() {
			 
		  System.out.println("Enter Doctor Name:");
		  String name = scan.nextLine();     
		 
		  System.out.println("Enter Doctor Phone no:");
		  long phone=scan.nextLong();
		  scan.nextLine(); 
		  System.out.println("Enter Specialization:");
		  String spl=scan.nextLine();
		  try {
			  String query="Insert into doctors(name, specialization,phone) values(?,?,?)";
			  PreparedStatement pst=con.prepareStatement(query);
			  pst.setString(1,name);
			  pst.setLong(3, phone);
			  pst.setString(2, spl);
			  int affectedRows=pst.executeUpdate();
			  if(affectedRows>0) {
				  	System.out.println("--Doctors Addded Successfully--");
			  }
			  else {
				  System.out.println("--Failed to Add Doctors--");
			  }
				  
		  }  
		  catch(SQLException e) {
			   e.printStackTrace();
		  }
			  
		  }
	  
		  
	  public  void  viewDoctors() {
		   String query="select * from doctors";
		   try {
			   PreparedStatement pst=con.prepareStatement(query);
			   ResultSet rs=pst.executeQuery();
			   System.out.println("Doctors:");
			   System.out.println("+-----------+---------+--------------------+------------------+");
			   System.out.println("| Doctor_ID |   Name  |    Specialization  |     Phone        |");
			   System.out.println("+-----------+---------+--------------------+------------------+");
			   while(rs.next()) {
				    int id=rs.getInt(1);
				    String name=rs.getString(2);
				    String Special=rs.getString(3);
				    String phone=rs.getString(4);
				    System.out.printf("| %-9s | %-7s | %-18s | %-16s |\n", id,name,Special,phone);
				    System.out.println("+-----------+---------+--------------------+------------------+");
				    
				    
			   }
			   
			   
		   }
		   catch(SQLException e) {
			   e.printStackTrace();
		  }
		   
	  }
	  public  boolean getDoctorBySpl(String spl) {
		   String query="SELECT * from doctors where  specialization=?";
		   try {
		   PreparedStatement pst=con.prepareStatement(query);
		   pst.setString(1,spl );
		   ResultSet rs=pst.executeQuery();
		   System.out.println("Doctors info by their Specialization");
		   System.out.println("+-----------+---------+--------------------+------------------+");
		   System.out.println("| Doctor_ID |   Name  |    Specialization  |     Phone        |");
		   System.out.println("+-----------+---------+--------------------+------------------+");
		  
		   while(rs.next()) {
			   int id=rs.getInt(1);
			    String name=rs.getString(2);
			    String Special=rs.getString(3);
			    String phone=rs.getString(4);
			    System.out.printf("| %-9s | %-7s | %-18s | %-16s |\n", id,name,Special,phone);
			    System.out.println("+-----------+---------+--------------------+------------------+");
			  
		   }
		   
		 }
		   catch(SQLException e) {
			   e.printStackTrace();
		  }
		   return false;
		   
	  }
	  
	  public  boolean getDoctorById(int id) {
		   String query="SELECT * from doctors where doctor_id=?";
		   try {
		   PreparedStatement pst=con.prepareStatement(query);
		   pst.setInt(1,id );
		   ResultSet rs=pst.executeQuery();
		   System.out.println("Doctors :");
		   System.out.println("+-----------+---------+--------------------+------------------+");
		   System.out.println("| Doctor_ID |   Name  |    Specialization  |     Phone        |");
		   System.out.println("+-----------+---------+--------------------+------------------+");
		   if(rs.next()) {
			   int id1=rs.getInt(1);
			    String name=rs.getString(2);
			    String Special=rs.getString(3);
			    String phone=rs.getString(4);
			    System.out.printf("| %-9s | %-7s | %-18s | %-16s |\n", id1,name,Special,phone);
			    System.out.println("+-----------+---------+--------------------+------------------+");
			    return true;
		   }
		   else {
			   return false;
		   }
		 }
		   catch(SQLException e) {
			   e.printStackTrace();
		  }
		   return false;
		   
	  }
	  
	  public void updateDoctors(String name,String Spl,long phone,int doc_id) throws SQLException {
		  String query = "UPDATE doctors SET name=? ,phone=?, specialization =? WHERE doctor_id=?";
		    PreparedStatement pst = con.prepareStatement(query);
		    pst.setString(1,name);
		    pst.setLong(2,phone);
		    pst.setString(3,Spl);
		    pst.setInt(4, doc_id);

		  int count=pst.executeUpdate();
		  if(count>=1){
		  System.out.println("Doctor details updated");
		  }
		  else {
			  System.out.println("Doctor with this id doesnot not exists");
		  }
	  }
}
