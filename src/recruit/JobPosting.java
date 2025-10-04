package recruit;

public class JobPosting {
    private int jobId;
    private String description;

    public JobPosting(int jobId, String description) {
        this.jobId = jobId;
        this.description = description;
    }

    public int getJobId() { return jobId; }
    public String getDescription() { return description; }

    public void displayJob() {
        System.out.println("Job ID: " + jobId + " | Description: " + description);
    }
}
