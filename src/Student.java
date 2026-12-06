import java.util.ArrayList;

public class Student {

    private String name;
    private String degreeLevel;
    private College college;
    private Major major;
    private String catalogYear;
    private ArrayList<String> completedCourses;

    public Student(
            String name,
            String degreeLevel,
            College college,
            Major major,
            String catalogYear) {

        this.name = name;
        this.degreeLevel = degreeLevel;
        this.college = college;
        this.major = major;
        this.catalogYear = catalogYear;

        completedCourses =
                new ArrayList<String>();
    }


    public String getName() {
        return name;
    }


    public String getDegreeLevel() {
        return degreeLevel;
    }


    public College getCollege() {
        return college;
    }


    public Major getMajor() {
        return major;
    }


    public String getCatalogYear() {
        return catalogYear;
    }


    public ArrayList<String> getCompletedCourses() {
        return completedCourses;
    }


    // Add completed course
    // Duplicate courses are ignored
    public boolean addCompletedCourse(
            String courseCode) {

        String formattedCourse =
                formatCourseCode(
                        courseCode
                );


        if (formattedCourse.isEmpty()) {
            return false;
        }


        if (completedCourses.contains(
                formattedCourse)) {

            return false;
        }


        completedCourses.add(
                formattedCourse
        );

        return true;
    }


    // Check if course is completed
    public boolean hasCompletedCourse(
            String courseCode) {

        return completedCourses.contains(
                formatCourseCode(
                        courseCode
                )
        );
    }


    // Automatically format course codes
    private String formatCourseCode(
            String courseCode) {

        if (courseCode == null) {
            return "";
        }


        courseCode =
                courseCode
                        .trim()
                        .toUpperCase();


        if (courseCode.isEmpty()) {
            return "";
        }


        // Remove spaces
        courseCode =
                courseCode.replaceAll(
                        "\\s+",
                        ""
                );


        // Add space between letters and numbers
        return courseCode.replaceFirst(
                "([A-Z]+)([0-9]+.*)",
                "$1 $2"
        );
    }
}