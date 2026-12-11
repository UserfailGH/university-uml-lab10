import java.util.Date;

public class Main {
    public static void main(String[] args) {
        University university = new University();
        
        Faculty fkn = new Faculty("Faculty of Computer Science");
        university.addFaculty(fkn);
        
        Institute seDept = new Institute("Software Engineering Department", "Building A, Room 101");
        fkn.addInstitute(seDept);

        Employee dean = new AdministrativePersonnel("111-22-3333", "Dr. Smith", "smith@uni.edu");
        university.addEmployee(dean);
        fkn.setDean(dean);
        
        Lecturer lecturer = new Lecturer("444-55-6666", "Dr. Johnson", "johnson@uni.edu", "Artificial Intelligence");
        university.addEmployee(lecturer);
        lecturer.attachToInstitute(seDept);
        
        Course aiCourse = new Course("CS101", "Intro to AI", 4);
        lecturer.addCourse(aiCourse);
        
        Project aiProject = new Project("AI Research", new Date(), new Date());
        lecturer.assignToProject(aiProject, 20);
        
        university.printUniversityInfo();
        lecturer.work();
        lecturer.teach();
    }
}