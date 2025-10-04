package recruit;

public class Application {
    private int applicationId;
    private JobPosting jobPosting;
    private Applicant applicant;
    private String status;

    public Application(int applicationId, JobPosting jobPosting, Applicant applicant) {
        this.applicationId = applicationId;
        this.jobPosting = jobPosting;
        this.applicant = applicant;
        this.status = "APPLIED";
    }

    public int getApplicationId() { return applicationId; }
    public String getStatus() { return status; }
    public JobPosting getJobPosting() { return jobPosting; }
    public Applicant getApplicant() { return applicant; }

    public void updateStatus(String status) { this.status = status; }

    public void displayApplication() {
        System.out.println("Application ID: " + applicationId +
                " | Applicant: " + applicant.getName() +
                " | Job: " + jobPosting.getDescription() +
                " | Status: " + status);
    }
}
