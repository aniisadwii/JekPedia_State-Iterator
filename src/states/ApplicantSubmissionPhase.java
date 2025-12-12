package states;

import models.Applicant;

public class ApplicantSubmissionPhase extends ApplicantPhase{

	public ApplicantSubmissionPhase(Applicant applicant) {
		super(applicant);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		applicant.setApplicantPhase(new ApplicantInterviewPhase(applicant));
		
	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Going Through Paperwork";
	}

}
