package recruit;

public class OnboardingTask {
    private int taskId;
    private Offer offer;
    private String status;

    public OnboardingTask(int taskId, Offer offer) {
        this.taskId = taskId;
        this.offer = offer;
        this.status = "PENDING";
    }

    public void complete() { status = "COMPLETED"; }

    public String getStatus() { return status; }

    public void displayTask() {
        System.out.println("Onboarding Task ID: " + taskId +
                " | Status: " + status);
    }
}
