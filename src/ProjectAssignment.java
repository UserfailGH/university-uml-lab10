public class ProjectAssignment {
    private Project project;
    private int hours;

    public ProjectAssignment(Project project, int hours) {
        this.project = project;
        this.hours = hours;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }
}