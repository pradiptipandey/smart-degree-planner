import java.util.ArrayList;

public class RequirementArea {

    private String areaName;
    private ArrayList<String> courseOptions;

    public RequirementArea(String areaName) {

        this.areaName = areaName;
        this.courseOptions =
                new ArrayList<String>();
    }


    public String getAreaName() {

        return areaName;
    }


    public ArrayList<String> getCourseOptions() {

        return courseOptions;
    }


    // Add a course that can satisfy this area
    public void addCourseOption(
            String courseCode) {

        courseOptions.add(
                formatCourseCode(
                        courseCode
                )
        );
    }


    // Check whether student completed
    // any course that satisfies this area
    public boolean isCompletedBy(
            Student student) {

        for (String courseCode :
                courseOptions) {

            if (student.hasCompletedCourse(
                    courseCode)) {

                return true;
            }
        }

        return false;
    }


    // Format course codes consistently
    private String formatCourseCode(
            String courseCode) {

        courseCode =
                courseCode
                        .trim()
                        .toUpperCase();

        courseCode =
                courseCode.replaceAll(
                        "\\s+",
                        ""
                );

        return courseCode.replaceFirst(
                "([A-Z]+)([0-9]+.*)",
                "$1 $2"
        );
    }


    @Override
    public String toString() {

        return areaName;
    }
}