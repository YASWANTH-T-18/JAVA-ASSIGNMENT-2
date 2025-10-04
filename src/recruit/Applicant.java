package recruit;

public class Applicant {
    private int applicantId;
    private String name;
    private String email;
    private String phone;

    public Applicant(int applicantId, String name, String email, String phone) {
        this.applicantId = applicantId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getApplicantId() { return applicantId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void displayApplicant() {
        System.out.println("Applicant: " + name + " | Email: " + email + " | Phone: " + phone);
    }
}
