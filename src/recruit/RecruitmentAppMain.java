package recruit;
import java.time.LocalDate;

public class RecruitmentAppMain {
    public static void main(String[] args) {
        // Step 1: Create job
        JobPosting job = new JobPosting(101, "Software Engineer");

        // Step 2: Create applicant
        Applicant applicant = new Applicant(1, "Arun", "arun@mail.com", "9876543210");

        // Step 3: Application
        Application app = new Application(201, job, applicant);
        app.displayApplication();

        // Step 4: Interview
        Interview interview = new Interview(301, app, "HR Manager", LocalDate.now());
        interview.setResult("PASSED");
        interview.displayInterview();

        // Step 5: Offer
        Offer offer = new Offer(401, app, "Software Engineer", 50000);
        offer.accept();
        offer.displayOffer();

        // Step 6: Onboarding
        OnboardingTask task = new OnboardingTask(501, offer);
        task.complete();
        task.displayTask();

        // Step 7: Employee Creation
        Employee emp = new Employee(601, applicant.getName(), applicant.getEmail(),
                applicant.getPhone(), "Software Engineer");
        emp.displayEmployee();
    }
}
