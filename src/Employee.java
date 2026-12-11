public abstract class Employee {
    private String socialSecurityNumber;
    private String name;
    private String email;

    public Employee(String socialSecurityNumber, String name, String email) {
        this.socialSecurityNumber = socialSecurityNumber;
        this.name = name;
        this.email = email;
    }

    public String getDetails() {
        return "Name: " + name + ", SSN: " + socialSecurityNumber + ", Email: " + email;
    }

    public abstract void work();

    public String getName() {
        return name;
    }
}