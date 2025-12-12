package states;

import models.Applicant;

public abstract class ApplicantPhase {
	protected Applicant applicant;

	public ApplicantPhase(Applicant applicant) {
		super();
		this.applicant = applicant;
	}
	
	public abstract void changePhase();
	public abstract String getPhaseInfo();

}
