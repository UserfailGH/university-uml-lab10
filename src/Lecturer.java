import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchEmployee {
    private List<Course> courses;

    public Lecturer(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email, researchArea);
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void teach() {
        System.out.println(getName() + " is teaching courses.");
        for (Course c : courses) {
            System.out.println("Teaching: " + c.getName() + " (" + c.getWeeklyDuration() + " hrs/week)");
        }
    }
}