import java.util.ArrayList;

public class DegreeRequirements {

    private ArrayList<Course> majorCourses;

    private ArrayList<RequirementArea> geAreas;

    private ArrayList<RequirementArea> universityAreas;


    public DegreeRequirements() {

        majorCourses =
                new ArrayList<Course>();

        geAreas =
                new ArrayList<RequirementArea>();

        universityAreas =
                new ArrayList<RequirementArea>();
    }


    // =========================
    // MAJOR REQUIREMENTS
    // =========================

    public void addMajorCourse(
            Course course) {

        majorCourses.add(course);
    }


    public ArrayList<Course>
            getMajorCourses() {

        return majorCourses;
    }


    public int countCompletedMajorCourses(
            Student student) {

        int completed = 0;


        for (Course course :
                majorCourses) {

            if (student.hasCompletedCourse(
                    course.getCourseCode())) {

                completed++;
            }
        }


        return completed;
    }


    // =========================
    // GENERAL EDUCATION
    // =========================

    public void addGEArea(
            RequirementArea area) {

        geAreas.add(area);
    }


    public ArrayList<RequirementArea>
            getGEAreas() {

        return geAreas;
    }


    public int countCompletedGEAreas(
            Student student) {

        int completed = 0;


        for (RequirementArea area :
                geAreas) {

            if (area.isCompletedBy(
                    student)) {

                completed++;
            }
        }


        return completed;
    }


    // =========================
    // UNIVERSITY REQUIREMENTS
    // =========================

    public void addUniversityArea(
            RequirementArea area) {

        universityAreas.add(area);
    }


    public ArrayList<RequirementArea>
            getUniversityAreas() {

        return universityAreas;
    }


    public int countCompletedUniversityAreas(
            Student student) {

        int completed = 0;


        for (RequirementArea area :
                universityAreas) {

            if (area.isCompletedBy(
                    student)) {

                completed++;
            }
        }


        return completed;
    }
}