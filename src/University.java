import java.util.ArrayList;
import java.util.List;

public class University {
    private int numberOfEmployees;
    private List<Faculty> faculties;
    private List<Employee> allEmployees;

    public University() {
        this.numberOfEmployees = 0;
        this.faculties = new ArrayList<>();
        this.allEmployees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        allEmployees.add(employee);
        numberOfEmployees++;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void printUniversityInfo() {
        System.out.println("University has " + numberOfEmployees + " employees.");
        for (Faculty f : faculties) {
            System.out.println("Faculty: " + f.getName() + ", Dean: " + 
                (f.getDean() != null ? f.getDean().getName() : "None"));
        }
    }
}