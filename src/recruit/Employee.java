package recruit;

public class Employee {
    private int employeeId;
    private String name;
    private String email;
    private String phone;
    private String position;

    public Employee(int employeeId, String name, String email, String phone, String position) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.position = position;
    }

    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId +
                " | Name: " + name +
                " | Position: " + position);
    }
}
