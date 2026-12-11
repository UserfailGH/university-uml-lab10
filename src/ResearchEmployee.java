import java.util.ArrayList;
import java.util.List;

public class ResearchEmployee extends Employee {
    private String researchArea;
    private List<Institute> institutes;
    private List<ProjectAssignment> projectAssignments;

    public ResearchEmployee(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email);
        this.researchArea = researchArea;
        this.institutes = new ArrayList<>();
        this.projectAssignments = new ArrayList<>();
    }

    public void attachToInstitute(Institute institute) {
        this.institutes.add(institute);
    }

    public void assignToProject(Project project, int hours) {
        this.projectAssignments.add(new ProjectAssignment(project, hours));
    }

    @Override
    public void work() {
        System.out.println(getName() + " is researching in " + researchArea);
    }
}