package states;

import models.Applicant;

public class ApplicantProblemSolvingPhase extends ApplicantPhase {

	public ApplicantProblemSolvingPhase(Applicant applicant) {
		super(applicant);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void changePhase() {
		applicant.setApplicantPhase(new ApplicantFinishPhase(applicant));

	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Solving Algorithm Problems";
	}

}
