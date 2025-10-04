package recruit;
import java.time.LocalDate;

public class Interview {
    private int interviewId;
    private Application application;
    private String interviewer;
    private LocalDate date;
    private String result;

    public Interview(int interviewId, Application application, String interviewer, LocalDate date) {
        this.interviewId = interviewId;
        this.application = application;
        this.interviewer = interviewer;
        this.date = date;
        this.result = "PENDING";
    }

    public void setResult(String result) {
        this.result = result;
        application.updateStatus(result.equals("PASSED") ? "INTERVIEW_PASSED" : "REJECTED");
    }

    public void displayInterview() {
        System.out.println("Interview ID: " + interviewId +
                " | Applicant: " + application.getApplicant().getName() +
                " | Interviewer: " + interviewer +
                " | Result: " + result);
    }
}
