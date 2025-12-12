package models;

import java.util.Random;

import states.ApplicantPhase;
import states.ApplicantSubmissionPhase;

public class Applicant {
	private String name;
	private int jobExperience;
	private String jobPreference;
	private String code;
	private ApplicantPhase applicantPhase;
	
	public Applicant(String name, int jobExperience, String jobPreference) {
		super();
		this.name = name;
		this.jobExperience = jobExperience;
		this.jobPreference = jobPreference;
		this.code = generateApplicantCode();
		this.applicantPhase = new ApplicantSubmissionPhase(this);
	}

	private String generateApplicantCode() {
		Random rand = new Random();
		String codeChar = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		String code = "";
		
		for(int i = 0; i < 5; i++) {
			code += codeChar.charAt(rand.nextInt(codeChar.length()));
		}	
		// TODO Auto-generated method stub
		return code;
	}
	
	public void displayInfo() {
		System.out.printf("Applicant Code: %s\n", code);
		System.out.printf("Applicant Name : %s\n", name);
		System.out.printf("Job Experience : %d\n", jobExperience);
		System.out.printf("Job Preference : %s\n", jobPreference);
		System.out.printf("Current Phase: %s\n", applicantPhase.getPhaseInfo());
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getJobExperience() {
		return jobExperience;
	}

	public void setJobExperience(int jobExperience) {
		this.jobExperience = jobExperience;
	}

	public String getJobPreference() {
		return jobPreference;
	}

	public void setJobPreference(String jobPreference) {
		this.jobPreference = jobPreference;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public ApplicantPhase getApplicantPhase() {
		return applicantPhase;
	}

	public void setApplicantPhase(ApplicantPhase applicantPhase) {
		this.applicantPhase = applicantPhase;
	}
	
	
	
	
	
	

}
