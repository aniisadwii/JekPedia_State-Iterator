package states;

import models.Applicant;

public class ApplicantInterviewPhase extends ApplicantPhase {

	public ApplicantInterviewPhase(Applicant applicant) {
		super(applicant);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void changePhase() {
		if(applicant.getJobPreference().equals("Backend Dev")) {
			applicant.setApplicantPhase(new ApplicantProblemSolvingPhase(applicant));
		} else {
			applicant.setApplicantPhase(new ApplicantUIUXTestPhase(applicant));
		}

	}

	@Override
	public String getPhaseInfo() {
		// TODO Auto-generated method stub
		return "Ongoing Interviews";
	}

}
