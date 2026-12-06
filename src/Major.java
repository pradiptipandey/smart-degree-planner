import java.util.ArrayList;

public class Major {

    private String name;
    private ArrayList<Course> requiredCourses;

    public Major(String name) {
        this.name = name;
        this.requiredCourses = new ArrayList<Course>();
    }

    public String getName() {
        return name;
    }

    public void addRequiredCourse(Course course) {
        requiredCourses.add(course);
    }

    public ArrayList<Course> getRequiredCourses() {
        return requiredCourses;
    }

    @Override
    public String toString() {
        return name;
    }
}