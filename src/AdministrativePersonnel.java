public class AdministrativePersonnel extends Employee {
    public AdministrativePersonnel(String socialSecurityNumber, String name, String email) {
        super(socialSecurityNumber, name, email);
    }

    @Override
    public void work() {
        System.out.println(getName() + " is doing administrative work.");
    }
}