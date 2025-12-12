package main;

import java.util.ArrayList;
import java.util.Scanner;

import iterators.FIFOIterator;
import models.Applicant;
import states.ApplicantPhase;

public class Main {
	private Scanner sc = new Scanner(System.in);
	private ArrayList<Applicant> applicants = new ArrayList<>();
	
	public static void main(String[] args) {
		new Main();
	}
	
	public Main() {
		while(true) {
			System.out.println("JekPedia");
			System.out.println("========");
			System.out.println("1.Register New Applicant Form");
			System.out.println("2.View Form");
			System.out.println("3.Exit");
			System.out.println(">>");
			
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				registerForm();
				break;
			case 2:
				viewForm();
				break;
			case 3:
				System.out.println("Thanks for your cooperation!");
				System.exit(0);
			default:
				System.out.println("Invalid choice");
				break;
			} 
			
		}
	}

	private void viewForm() {
		// TODO Auto-generated method stub
		if(applicants.isEmpty()) {
			System.out.println("No data submitted!");
			return;
		}
		
		FIFOIterator<Applicant> applicantFIFOIterator = new FIFOIterator<>(applicants);
		
		while(applicantFIFOIterator.hasNext()) {
			Applicant applicant = applicantFIFOIterator.getNext();
			
			applicant.displayInfo();
			System.out.println();
			
			String choice = "";
			do {
				System.out.println("Preview next application form? [N for next | Q to quit]: ");
				choice = sc.nextLine();
			} while (!choice.equals("N") && !choice.equals("Q"));
			
			System.out.println();
			
			if(choice.equals("N")) {
				applicant.getApplicantPhase().changePhase();
			} else {
				return;
			}
		}
		
		
		
		
		
	}

	private void registerForm() {
		// TODO Auto-generated method stub
		String name = "";
		
		do {
			System.out.println("Input name [cannot be empty]: ");
			name = sc.nextLine();
		} while (name.isEmpty());
		
		int jobExperience;
		do {
			System.out.println("Input job experience [cannot be empty]: ");
			jobExperience = sc.nextInt();
			sc.nextLine();
		} while (jobExperience <= 1);
		
		String jobPreference = "";
		do {
			System.out.println("Input job preference [Backend Dev | Frontend Dev][case sensitive]: ");
			jobPreference = sc.nextLine();
		} while (!jobPreference.equals("BackendDev") && !jobPreference.equals("FrontendDev"));
		
		Applicant applicant = new Applicant(name, jobExperience, jobPreference);
		applicants.add(applicant);
		
		System.out.println("Data Submitted!");
	}

}
