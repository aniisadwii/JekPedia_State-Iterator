package states;

import models.Applicant;

public class ApplicantUIUXTestPhase extends ApplicantPhase {

	public ApplicantUIUXTestPhase(Applicant applicant) {
		super(applicant);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void changePhase() {
		// TODO Auto-generated method stub
		applicant.setApplicantPhase(new ApplicantFinishPhase(applicant));

	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Designing Application UI UX";
	}

}
