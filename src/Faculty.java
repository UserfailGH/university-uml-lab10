import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes;

    public Faculty(String name) {
        this.name = name;
        this.institutes = new ArrayList<>();
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        this.institutes.add(institute);
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }
}