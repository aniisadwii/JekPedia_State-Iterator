package states;

import models.Applicant;

public class ApplicantFinishPhase extends ApplicantPhase {

	public ApplicantFinishPhase(Applicant applicant) {
		super(applicant);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		

	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Applicant Successfully Saved";
	}

}
