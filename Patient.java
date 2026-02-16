package de.buw.se4de;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


// class Patient for storing Patient's information
	public class Patient {

		private ArrayList<String> p = new ArrayList<String>();
		private Scanner sc = new Scanner(System.in);
		private registeredPatients rp = new registeredPatients();
		private CSVScanner csvReader = new CSVScanner();
		private String registered;
		private String changes;
		private String name;
		private String bd;
		private String in;
		
		// Instance of Patient for getting the Users information from consul
		public Patient() {
			System.out.println("Are you already registered as a Patient? Type 'yes' or 'no': ");
			this.registered = sc.nextLine();			
			if (this.registered.toLowerCase().equals("yes")) {
				checkPatient();
			}			
			else if(this.registered.toLowerCase().equals("no")) {
				generatePatient();
			}
			else {
				System.out.println("Wrong input, try again!");
				Patient a = new Patient();
			}
		}
		
		// Generates new patient & adds to CSVfile 
		public void generatePatient() {		
			System.out.println(App.DIVISION);
			System.out.println("Enter your Full name: ");
			this.name = sc.nextLine();
			p.add(this.name);
			System.out.println("Enter your date of birth(DD/MM/YYYY): ");
			this.bd = sc.nextLine();
			p.add(this.bd);
			System.out.println("Enter your insurance No.: ");
			this.in = sc.nextLine();
			p.add(this.in);
			
			boolean isRegistered = isRegistered();
			
			if(isRegistered) {
				System.out.println(App.DIVISION);
				System.out.println("This Insurance No. is already registered!");
				printRecord();
				commitChanges();
			}
			else {
				this.csvReader.addToFile(p, "patients");
				System.out.println("You are registered! ");
			}
			
		}
		
		//Searches CSV for Patient, if found prints data, if not registers patient as new one
		public void checkPatient() {
			System.out.println(App.DIVISION);
			System.out.println("Welcome back! Please enter your insurance no.: ");
			this.in = sc.nextLine();
			boolean patientRegistered = isRegistered();
					
			
			if(patientRegistered) {
				printRecord();
				commitChanges();						
			}			
			else {
				System.out.println("Sorry, can't find your patient record, please register!");
				generatePatient();
			}
		}
		
		public boolean isRegistered() {
			
			boolean patientRegistered = false;
			
			for(ArrayList<String> list : rp.get_patients_data()) {
				
				if(list.contains(this.in)) {
					this.name = list.get(0);
					this.bd = list.get(1);
					patientRegistered = true;		
				}
			}
			
			return patientRegistered;			
		}
		
		public void commitChanges() {
			System.out.println(App.DIVISION);
			System.out.println("Do you want to commit changes? Type 'yes' or 'no': ");
			this.changes = sc.nextLine();
			if (this.changes.toLowerCase().equals("yes")) {
			
			    ArrayList<String> patientremove = new ArrayList<String>();
							
				for(ArrayList<String> list : rp.get_patients_data()) {					
					if(list.contains(this.in)) {
						patientremove = list;						
					}
				}
				
				this.csvReader.removeFromFile(patientremove, "patients");
			
				System.out.println(App.DIVISION);
				System.out.println("Enter your Full name: ");
				this.name = sc.nextLine();
				p.add(this.name);
				System.out.println("Enter your date of birth(DD/MM/YYYY): ");
				this.bd = sc.nextLine();
				p.add(this.bd);
				System.out.println("Enter your insurance No.: ");
				this.in = sc.nextLine();
				p.add(this.in);
				
				this.csvReader.addToFile(p, "patients");
				System.out.println("You are registered! ");
			}	
		}
		
		//Prints complete Patient Record
		public void printRecord() {
			System.out.println(App.DIVISION);
			System.out.println("Patient record found! Your data: ");
			System.out.println("Name:          " + getName());
			System.out.println("Birthday:      " + getBirthday());
			System.out.println("Insurance no.: " + getInsureNo());
		}

		public String getName() {
			return this.name;
		}

		public String getBirthday() {
			return this.bd;
		}

		public String getInsureNo() {
			return this.in;
		}

		public void setName(String name) {
			this.name = name;
		}

		public void setBirthday(String dateOfBirth) {
			this.bd = dateOfBirth;
		}

		public void setInsurNo(String InsureNo) {
			this.in = InsureNo;
		}

	}