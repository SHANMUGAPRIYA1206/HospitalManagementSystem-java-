package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
	
	
	 public static void main (String [] args) {
		  try {
			  String url="jdbc:mysql://localhost:3306/hospital_db";
			  String user="root";
			  String pass="Priya@12";
			  Connection con= DriverManager.getConnection(url,user,pass);
			  Scanner scan=new Scanner(System.in);
			  Patient p=new Patient(con,scan);
			  Doctors d=new Doctors(con,scan);
			  Login log=new Login(con,scan);
			  Billing b=new Billing(con,scan);
			  
			  //login
			  System.out.println("--Welcome to Login Dashboard---");
			  System.out.println();
			  System.out.println("--Doctor or Patient--");
			  System.out.println("---If You are a Doctor/Admin Enter 1---");
			  System.out.println("---If You are a Patient Enter 2---");
			  System.out.println("--ENTER:");
			  
			  int role=scan.nextInt();
			  scan.nextLine();
			  if(role==1) {
				  System.out.println("--Opening Doctor Access--");
				  boolean r=log.doctorLogin();
				  if(r==true) {
					  
					  while(true) {
						  
					  System.out.println("-------HOSPITAL MANAGEMENT SYSTEM---------");
					 
					  System.out.println("------ DOCTOR / ADMIN MENU ------");
					  System.out.println("1. Add Patient");
					  System.out.println("2. View Patients");
					 
					  System.out.println("3. Update Patient");
					  System.out.println("4. Add Doctor");
					  System.out.println("5. View Doctors");
					  System.out.println("6. Update Doctor");
					  System.out.println("7. View Doctors by Specialization");
					  System.out.println("8. Book Appointment");
					  System.out.println("9. View Appointments");
					  System.out.println("10. Cancel Appointment");
					  System.out.println("11. AllBilling");
					  System.out.println("12. View Bills By Patient ID");
					  System.out.println("13. Add Bill");
					  System.out.println("14. Bill Update");
					  System.out.println("15. Delete Bill");
					  System.out.println("16. View Patient By Id");
					  System.out.println("17. Exit");
					  
					  
					  
					 
					  
					  System.out.println("Enter your Choice to select menu option:");
					  	int choice=scan.nextInt();
					  	scan.nextLine();
					  	
					  	switch(choice) {
					  	
					  	case 1:
					  		System.out.println();
					  		System.out.println("--Adding Patients data--");
					  		System.out.println();
					  		p.addPatient();
					  		System.out.println();
					  		break;
					  		//Add patient
					  	case 2:
					  		System.out.println();
					  		System.out.println("--View All Patients data--");
					  		System.out.println();
					  		p.viewPatients();
					  		System.out.println();
					  		break;
					  	     //view patient
					  	case 3:
					  		System.out.println();
					  		System.out.println("----Patient details Updation-----");
					  		System.out.println();
					  		
					  		System.out.println("Enter  patient id :");
					  		int id3=scan.nextInt();
					  		scan.nextLine();
					  		System.out.println("Enter  patient Name:");
					  		String name=scan.nextLine();

					  		System.out.println("Enter  patient age:");
					  		int age=scan.nextInt();
					  		System.out.println("Enter phone number:");
					  		long phone=scan.nextLong();
					  		scan.nextLine();
					
					  		System.out.println("Enter  patient address:");
					  		String address=scan.nextLine();
					  		p.updatePatient(id3,name,age,phone,address);
					  		break;
					  	
					  	case 4:
					  		System.out.println();
					  		System.out.println("----Add Doctors Data----");
					  		System.out.println();
					  		
					  		d.addDoctors();
					  		break;
					  	case 5:
					  		System.out.println();
					  		System.out.println("----View All Doctors in the Hospital-----");
					  		System.out.println();
					  		
					  		d.viewDoctors();
					  		System.out.println();
					  		break;
					  		//view doctors
					  	case 6:
					  		System.out.println();
					  		System.out.println("----Doctors details Updation----- ");
					  		System.out.println();
					  		System.out.println("Enter doctor's Name:");
					  		String doc_name=scan.nextLine();
					  		System.out.println("Enter doctor id:");
					  		int doc_id=scan.nextInt();
					  		scan.nextLine();
					  		System.out.println("Enter doctor phone no:");
					  		long doc_phone=scan.nextLong();
					  		scan.nextLine();
					  		System.out.println("Enter doctor Specialization:");
					  		String doc_spl=scan.nextLine();
					  		
					  		d.updateDoctors( doc_name,doc_spl,doc_phone,doc_id);
					  		break;
					  	
					  	case 7:
					  	  System.out.println("-------------------------------------------------");
					  		 System.out.println("Available Doctor Categories in Our Hospital:");
					  	    System.out.println("-------------------------------------------------");
					  	    System.out.println("1. Physician");
					  	    System.out.println("2. Cardiologist");
					  	    System.out.println("3. Neurologist");
					  	    System.out.println("4. Orthopedic");
					  	    System.out.println("5. Pediatrician");
					  	    System.out.println("6. Dermatologist");
					  	    System.out.println("7. Gynecologist");
					  	    System.out.println("8. Dentist");
					  	    System.out.println("9. Psychiatrist");
					  	    System.out.println("10. ENT Specialist");
					  	    System.out.println("-------------------------------------------------");
					  		System.out.println("Enter specialization:");
					  		String spl=scan.nextLine();
					  		d.getDoctorBySpl(spl);
					  		System.out.println("--Do you want to Book Appointment Enter your choice as 8--");
					  		System.out.println();
					  		break;
					  		
					  	case 8:
					  		System.out.println();
					  		System.out.println("----Booking Appointment----- ");
					  		System.out.println();
					  		bookAppointment(p,d,con,scan);
					  		System.out.println();
					  		break;
					  		//book appointment
					  	case 9:
					  		System.out.println();
					  		System.out.println("---- Appointment Table----- ");
					  		System.out.println();
					  		p.viewAppointment();
					  		System.out.println("--Do you want to cancel Appointment Enter your choice as 10--");
					  		break;
					  	case 10:
					  		System.out.println();
					  		System.out.println("--Appointment Cancellation--");
					  		System.out.println();
					  		System.out.println("Enter  date:");
					  		String date=scan.nextLine();
					  		System.out.println("Enter appointmnet id:");
					  		int id2=scan.nextInt();
					  		p.cancelAppointment( date, id2) ;
					  		break;
					  		
					  	
					  	case 11:
					  		System.out.println();
					  		System.out.println("---Bills---");
					  		System.out.println();
					  		b.viewAllBills();
					  		break;
					  	case 12:
					  		System.out.println();
					  		System.out.println("---View Bill By Patient Id---");
					  		System.out.println();
					  		System.out.println("Enter Patient id:");
					  		int pat_id=scan.nextInt();
					  		b.viewPatientBills(pat_id);
					  		break;
					  	case 14:
					  		System.out.println();
					  		System.out.println("---Bills Updation---");
					  		System.out.println();
					  		System.out.println("Enter Bill id:");
					  		int billId=scan.nextInt();
					  		System.out.println("Enter Amount:");
					  		double amt=scan.nextInt();
					  		b. updateBill(billId,amt);
					  		break;
					  	case 15:
					  		System.out.println();
					  		System.out.println("---Delete Bills---");
					  		System.out.println();
					  		
					  		System.out.println("Enter Bill id:");
					  		int billId_to_del=scan.nextInt();
					  		b. deleteBill(billId_to_del);
					  		break;
					  	case 13:
					  		System.out.println();
					  		System.out.println("---Add Bills---");
					  		System.out.println();
					  		System.out.println("Enter Patient id:");
					  		int pat_id1=scan.nextInt();
					  		System.out.println("Enter Doctor id:");
					  		int doc_id1=scan.nextInt();
					  		System.out.println("Enter Appointment id:");
					  		int app_id=scan.nextInt();
				
					  		System.out.println("Enter Amount:");
					  		double amount=scan.nextInt();
					  		b.addBill(pat_id1,doc_id1,app_id,  amount);
					  		break;
					  		
					  	case 16:
					  		System.out.println();
					  		System.out.println("---Getting Patient Details through ID---");
					  		System.out.println("Enter patient id:");
					  		int id=scan.nextInt();
					  		p.getPatientById(id);
					  		break;
					  		
					  	case 17:
					  		System.out.println("----Existing-----");
					  		System.out.println("Thanks for visiting We are here to take care of Your Health");
					  		break;
					  		//exit
					  	default:
					  		System.out.println("Enter valid choice!!!");
					  		break;
					  		
					  		
					  	}
					  	
				  }
					  
				  }
				  
			  }
			  else if (role == 2) {
				     boolean loggedIn = log.patientLogin();
				    if (loggedIn==true) {
				        // Patient Restricted Menu
				        while(true) {
				        	System.out.println("-------HOSPITAL MANAGEMENT SYSTEM---------");
				        	System.out.println();
				        	System.out.println("--Patient Menu--");
				        	
				            System.out.println("1. View Doctors by Specialization");
				            System.out.println("2. Book Appointment");
				            System.out.println("3. Cancel Appointment");
				            System.out.println("4. View Bill");
				          
							  System.out.println("5. View Bills By Patient ID");
				            System.out.println("6. Exit");
				            System.out.println("Enter your Choice to select menu option:");
						  	int choice=scan.nextInt();
						  	scan.nextLine();
						  	
			
						  	switch(choice) {
						  	
						  	case 1:
						  		 System.out.println("-------------------------------------------------");
						  		 System.out.println("Available Doctor Categories in Our Hospital:");
						  	    System.out.println("-------------------------------------------------");
						  	    System.out.println("1. Physician");
						  	    System.out.println("2. Cardiologist");
						  	    System.out.println("3. Neurologist");
						  	    System.out.println("4. Orthopedic");
						  	    System.out.println("5. Pediatrician");
						  	    System.out.println("6. Dermatologist");
						  	    System.out.println("7. Gynecologist");
						  	    System.out.println("8. Dentist");
						  	    System.out.println("9. Psychiatrist");
						  	    System.out.println("10. ENT Specialist");
						  	    System.out.println("-------------------------------------------------");
						  		System.out.println("Enter specialization:");
						  		String spl=scan.nextLine();
						  		d.getDoctorBySpl(spl);
						  		System.out.println("--Do you want to Book Appointment Enter your choice as 2--");
						  		System.out.println();
						  		break;
						  		
						  	case 2:
						  		System.out.println();
						  		System.out.println("---Booking Appointmnet---");
						  		System.out.println();
						  		bookAppointment(p,d,con,scan);
						  		System.out.println();
						  		break;
						  		//book appointment
						  	
						  	case 3:
						  		System.out.println("--Appointment Cancellation--");
						  		System.out.println("Enter  date:");
						  		String date=scan.nextLine();
						  		System.out.println("Enter appointmnet id:");
						  		int id2=scan.nextInt();
						  		p.cancelAppointment( date, id2) ;
						  		break;
						  	case 4:
						  		
						  		System.out.println("---Bills---");
						  		System.out.println();
						  		b.viewAllBills();
						  		break;
						  	case 5:
						  		System.out.println("---View Bill By Patient Id---");
						  		System.out.println();
						  		System.out.println("Enter Patient id:");
						  		int pat_id=scan.nextInt();
						  		b.viewPatientBills(pat_id);
						  		break;
						  		
						  	case 6:
						  		System.out.println("----Existing-----");
						  		System.out.println("Thanks for Visiting!! We are Here to Take Care of Your Health.");
						  		break;
						  		//exit
						  	default:
						  		System.out.println("Enter valid choice!!!");
						  		break;
						  		
						  		
						  	}
						  	
					  }
				            
				        }
				    
			  
	
			 
				  	
			  }
		  }
	 			catch(SQLException e) {
	 					e.printStackTrace();
		 	
		  }
	 
	
	 }
	 
	 public  static void bookAppointment(Patient  p,Doctors d,Connection con,Scanner scan) {
		 	System.out.print("Enter  patient ID:");
		 	int patientId=scan.nextInt();
		 	System.out.print("Enter Doctor ID:");
		 	int doctorId=scan.nextInt();
		 	System.out.print("Enter appointment date (YYYY-MM-DD):");
		 	String appointmentDate = scan.next();
		 	if(p.getPatientById(patientId) && d.getDoctorById(doctorId)) {
		 		
		 		if(checkDocAvailability(doctorId,appointmentDate,con)) {
		 				String appointmentQuery="Insert into appointments(patient_id,doctor_id,appointment_date) values(?,?,?)";
		 				try {
		 					PreparedStatement pst=con.prepareStatement(appointmentQuery);
		 					pst.setInt(1, patientId);
		 					pst.setInt(2, doctorId);
		 					pst.setString(3, appointmentDate);
		 					int rowsAffected=pst.executeUpdate();
		 					if(rowsAffected>0) {
		 						System.out.println("Appointment Booked!");
		 					}
		 					else {
		 						System.out.println("Failed to Book Appointment!");
		 					}
		 				}
		 				catch(SQLException e) {
		 					e.printStackTrace();
		 				}
		 		}
		 		else {
		 			System.out.println("Doctors not available on this date!!");
		 		}
		 	
		 	}
		 	else {
		 		System.out.println("Either Doctor or patient doesnot exist!!!");
		 		
		 	}
		 	
	 }
	 public static boolean checkDocAvailability(int doctorId,String appointmentDate,Connection con) {
		 String query="SELECT count(*) from appointments where doctor_id= ? and appointment_date=?";
		 try {
			 	PreparedStatement pst=con.prepareStatement(query);
			 	pst.setInt(1, doctorId);
			 	pst.setString(2,appointmentDate);
			 	ResultSet rs=pst.executeQuery();
			 	if(rs.next()) {
			 		int count=rs.getInt(1);
			 		if(count==0) {
			 			return true;
			 			}
			 		else {
			 			return false;
			 			
			 		}
			 	}
			 	
		 }
		 catch(SQLException e) {
			 e.printStackTrace();
		 }
		 return false;
	 }
}


