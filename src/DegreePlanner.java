import java.util.ArrayList;

public class DegreePlanner {

    // Check if student can take a course
    public boolean canTakeCourse(
            Student student,
            Course course) {

        for (String prerequisite :
                course.getPrerequisites()) {

            if (!student.hasCompletedCourse(
                    prerequisite)) {

                return false;
            }
        }

        return true;
    }


    // Calculate percentage
    private double calculatePercentage(
            int completed,
            int total) {

        if (total == 0) {
            return 0;
        }

        return ((double) completed / total) * 100;
    }


    // =========================
    // DEGREE PROGRESS
    // =========================

    public void showDegreeProgress(
            Student student,
            DegreeRequirements requirements) {

        int majorCompleted =
                requirements
                        .countCompletedMajorCourses(
                                student
                        );

        int geCompleted =
                requirements
                        .countCompletedGEAreas(
                                student
                        );

        int universityCompleted =
                requirements
                        .countCompletedUniversityAreas(
                                student
                        );


        int majorTotal =
                requirements
                        .getMajorCourses()
                        .size();

        int geTotal =
                requirements
                        .getGEAreas()
                        .size();

        int universityTotal =
                requirements
                        .getUniversityAreas()
                        .size();


        System.out.println();
        System.out.println("DEGREE PROGRESS");
        System.out.println("==============================");


        System.out.println(
                "Major Requirements: "
                + majorCompleted
                + " / "
                + majorTotal
                + " ("
                + String.format(
                        "%.0f",
                        calculatePercentage(
                                majorCompleted,
                                majorTotal
                        )
                )
                + "%)"
        );


        if (student
                .getDegreeLevel()
                .equals("Bachelor's")) {

            System.out.println(
                    "General Education: "
                    + geCompleted
                    + " / "
                    + geTotal
                    + " ("
                    + String.format(
                            "%.0f",
                            calculatePercentage(
                                    geCompleted,
                                    geTotal
                            )
                    )
                    + "%)"
            );
        }


        System.out.println(
                "University Requirements: "
                + universityCompleted
                + " / "
                + universityTotal
                + " ("
                + String.format(
                        "%.0f",
                        calculatePercentage(
                                universityCompleted,
                                universityTotal
                        )
                )
                + "%)"
        );
    }


    // =========================
    // REMAINING MAJOR COURSES
    // =========================

    public void showRemainingMajorCourses(
            Student student,
            DegreeRequirements requirements) {

        System.out.println();
        System.out.println("REMAINING MAJOR COURSES");
        System.out.println("==============================");

        boolean foundCourse = false;


        for (Course course :
                requirements.getMajorCourses()) {

            if (!student.hasCompletedCourse(
                    course.getCourseCode())) {

                System.out.println(
                        "- " + course
                );

                foundCourse = true;
            }
        }


        if (!foundCourse) {

            System.out.println(
                    "All major courses completed!"
            );
        }
    }


    // =========================
    // REMAINING GE AREAS
    // =========================

    public void showRemainingGEAreas(
            Student student,
            DegreeRequirements requirements) {

        System.out.println();
        System.out.println("REMAINING GE REQUIREMENTS");
        System.out.println("==============================");

        boolean foundArea = false;


        for (RequirementArea area :
                requirements.getGEAreas()) {

            if (!area.isCompletedBy(student)) {

                System.out.println(
                        "- " + area.getAreaName()
                );

                foundArea = true;
            }
        }


        if (!foundArea) {

            System.out.println(
                    "All GE requirements completed!"
            );
        }
    }


    // =========================
    // REMAINING UNIVERSITY
    // =========================

    public void showRemainingUniversityAreas(
            Student student,
            DegreeRequirements requirements) {

        System.out.println();

        System.out.println(
                "REMAINING UNIVERSITY REQUIREMENTS"
        );

        System.out.println(
                "=============================="
        );

        boolean foundArea = false;


        for (RequirementArea area :
                requirements
                        .getUniversityAreas()) {

            if (!area.isCompletedBy(student)) {

                System.out.println(
                        "- " + area.getAreaName()
                );

                foundArea = true;
            }
        }


        if (!foundArea) {

            System.out.println(
                    "All university requirements completed!"
            );
        }
    }


    // =========================
    // AVAILABLE NEXT COURSES
    // =========================

    public void showAvailableCourses(
            Student student,
            DegreeRequirements requirements) {

        System.out.println();
        System.out.println("AVAILABLE NEXT COURSES");
        System.out.println("==============================");

        boolean foundCourse = false;


        for (Course course :
                requirements.getMajorCourses()) {

            if (!student.hasCompletedCourse(
                    course.getCourseCode())
                    &&
                    canTakeCourse(
                            student,
                            course
                    )) {

                System.out.println(
                        "- " + course
                );

                foundCourse = true;
            }
        }


        if (!foundCourse) {

            System.out.println(
                    "No available courses found."
            );
        }
    }


    // =========================
    // SMART SEMESTER PLAN
    // =========================

    public void showRecommendedSemester(
            Student student,
            DegreeRequirements requirements) {

        ArrayList<Course> availableCourses =
                new ArrayList<Course>();


        // Find courses student can take
        for (Course course :
                requirements.getMajorCourses()) {

            if (!student.hasCompletedCourse(
                    course.getCourseCode())
                    &&
                    canTakeCourse(
                            student,
                            course
                    )) {

                availableCourses.add(course);
            }
        }


        System.out.println();

        System.out.println(
                "RECOMMENDED NEXT SEMESTER"
        );

        System.out.println(
                "=============================="
        );


        if (availableCourses.isEmpty()) {

            System.out.println(
                    "No major courses available "
                    + "to recommend."
            );

            return;
        }


        int recommendedUnits = 0;
        int courseNumber = 1;


        for (Course course :
                availableCourses) {

            // Keep recommendation at 15 units or less
            if (recommendedUnits
                    + course.getUnits()
                    <= 15) {

                System.out.println(
                        courseNumber
                        + ". "
                        + course
                );

                recommendedUnits +=
                        course.getUnits();

                courseNumber++;
            }
        }


        System.out.println();

        System.out.println(
                "Recommended Major Units: "
                + recommendedUnits
        );


        if (recommendedUnits < 12) {

            System.out.println(
                    "Tip: You may have room for "
                    + "GE or university requirement courses."
            );
        }
    }
}