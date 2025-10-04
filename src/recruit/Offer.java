package recruit;

public class Offer {
    private int offerId;
    private Application application;
    private String position;
    private double salary;
    private String status;

    public Offer(int offerId, Application application, String position, double salary) {
        this.offerId = offerId;
        this.application = application;
        this.position = position;
        this.salary = salary;
        this.status = "OFFERED";
    }

    public void accept() { status = "ACCEPTED"; }
    public void reject() { status = "REJECTED"; }

    public void displayOffer() {
        System.out.println("Offer ID: " + offerId +
                " | Position: " + position +
                " | Salary: " + salary +
                " | Status: " + status);
    }

    public String getStatus() { return status; }
    public Application getApplication() { return application; }
}
