
public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private double salary;

    // Getters
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString method
    @Override
    public String toString() {
        return "ID: " + id +
                ", First Name: " + firstName +
                ", Last Name: " + lastName +
                ", Salary: " + salary;
    }
}
