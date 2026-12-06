import java.util.ArrayList;

public class Course {

    private String courseCode;
    private String courseName;
    private int units;
    private ArrayList<String> prerequisites;

    public Course(String courseCode, String courseName, int units) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.units = units;
        this.prerequisites = new ArrayList<String>();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getUnits() {
        return units;
    }

    public ArrayList<String> getPrerequisites() {
        return prerequisites;
    }

    public void addPrerequisite(String courseCode) {
        prerequisites.add(courseCode);
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName + " (" + units + " units)";
    }
}