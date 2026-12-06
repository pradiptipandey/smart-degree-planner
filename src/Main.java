import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("SMART DEGREE PLANNER");
        System.out.println("====================");

        // NAME
        System.out.print("Enter your name: ");
        String studentName = input.nextLine();

        // DEGREE LEVEL
        System.out.println();
        System.out.println("SELECT YOUR DEGREE LEVEL");
        System.out.println("1. Bachelor's");
        System.out.println("2. Master's");

        System.out.print("Enter choice: ");
        int degreeChoice = input.nextInt();
        input.nextLine();

        String degreeLevel;

        if (degreeChoice == 1) {
            degreeLevel = "Bachelor's";
        } else if (degreeChoice == 2) {
            degreeLevel = "Master's";
        } else {
            System.out.println("Invalid choice.");
            input.close();
            return;
        }

        // COLLEGE DATABASE
        CollegeDatabase collegeDatabase =
                new CollegeDatabase();

        College selectedCollege = null;

        // SEARCH FOR COLLEGE
        while (selectedCollege == null) {

            System.out.println();
            System.out.println("SEARCH FOR YOUR COLLEGE");
            System.out.println("=======================");

            System.out.print("Enter college name: ");

            String collegeSearch =
                    input.nextLine();

            ArrayList<College> matches =
                    collegeDatabase.searchColleges(
                            collegeSearch
                    );

            if (matches.isEmpty()) {

                System.out.println();
                System.out.println(
                        "No matching colleges found."
                );

                System.out.println(
                        "Please try another search."
                );

                continue;
            }

            System.out.println();
            System.out.println("MATCHING COLLEGES");
            System.out.println("=================");

            for (int i = 0;
                 i < matches.size();
                 i++) {

                System.out.println(
                        (i + 1)
                        + ". "
                        + matches.get(i).getName()
                );
            }

            System.out.print("Enter choice: ");

            if (!input.hasNextInt()) {

                System.out.println(
                        "Please enter a number."
                );

                input.nextLine();
                continue;
            }

            int collegeChoice =
                    input.nextInt();

            input.nextLine();

            if (collegeChoice >= 1
                    &&
                    collegeChoice <= matches.size()) {

                selectedCollege =
                        matches.get(
                                collegeChoice - 1
                        );

            } else {

                System.out.println(
                        "Invalid college choice."
                );
            }
        }


        // LOAD PROGRAMS
        System.out.println();

        System.out.println(
                "Loading programs for "
                + selectedCollege.getName()
                + "..."
        );

        ProgramDatabase programDatabase =
                new ProgramDatabase();

        ArrayList<Major> availablePrograms =
                programDatabase.getPrograms(
                        selectedCollege.getName(),
                        degreeLevel
                );


        if (availablePrograms.isEmpty()) {

            System.out.println();

            System.out.println(
                    "No "
                    + degreeLevel
                    + " programs were found for "
                    + selectedCollege.getName()
                    + "."
            );

            input.close();
            return;
        }


        // MAJOR SEARCH
        Major selectedMajor = null;

        while (selectedMajor == null) {

            System.out.println();

            System.out.println(
                    "SEARCH FOR YOUR MAJOR / PROGRAM"
            );

            System.out.println(
                    "==============================="
            );

            System.out.print(
                    "Enter major name: "
            );

            String majorSearch =
                    input.nextLine()
                            .trim()
                            .toLowerCase();


            ArrayList<Major> majorMatches =
                    new ArrayList<Major>();


            for (Major major :
                    availablePrograms) {

                if (major
                        .getName()
                        .toLowerCase()
                        .contains(majorSearch)) {

                    majorMatches.add(
                            major
                    );
                }
            }


            if (majorMatches.isEmpty()) {

                System.out.println();

                System.out.println(
                        "No matching programs found."
                );

                System.out.println(
                        "Try another search."
                );

                continue;
            }


            System.out.println();

            System.out.println(
                    "MATCHING PROGRAMS"
            );

            System.out.println(
                    "================="
            );


            for (int i = 0;
                 i < majorMatches.size();
                 i++) {

                System.out.println(
                        (i + 1)
                        + ". "
                        + majorMatches
                                .get(i)
                                .getName()
                );
            }


            System.out.print(
                    "Enter choice: "
            );


            if (!input.hasNextInt()) {

                System.out.println(
                        "Please enter a number."
                );

                input.nextLine();
                continue;
            }


            int majorChoice =
                    input.nextInt();

            input.nextLine();


            if (majorChoice >= 1
                    &&
                    majorChoice
                    <= majorMatches.size()) {

                selectedMajor =
                        majorMatches.get(
                                majorChoice - 1
                        );

            } else {

                System.out.println(
                        "Invalid program choice."
                );
            }
        }


        // CATALOG YEAR
        System.out.println();

        System.out.println(
                "SELECT YOUR CATALOG YEAR"
        );

        System.out.println(
                "1. 2024-2025"
        );

        System.out.println(
                "2. 2025-2026"
        );

        System.out.println(
                "3. 2026-2027"
        );

        System.out.print(
                "Enter choice: "
        );


        if (!input.hasNextInt()) {

            System.out.println(
                    "Please enter a number."
            );

            input.close();
            return;
        }


        int catalogChoice =
                input.nextInt();

        input.nextLine();


        String catalogYear;


        if (catalogChoice == 1) {

            catalogYear =
                    "2024-2025";

        } else if (catalogChoice == 2) {

            catalogYear =
                    "2025-2026";

        } else if (catalogChoice == 3) {

            catalogYear =
                    "2026-2027";

        } else {

            System.out.println(
                    "Invalid catalog year."
            );

            input.close();
            return;
        }


        // CREATE STUDENT
        Student student =
                new Student(
                        studentName,
                        degreeLevel,
                        selectedCollege,
                        selectedMajor,
                        catalogYear
                );


        // COMPLETED COURSES
        System.out.println();

        System.out.print(
                "How many courses have you completed? "
        );


        if (!input.hasNextInt()) {

            System.out.println(
                    "Please enter a number."
            );

            input.close();
            return;
        }


        int numberOfCourses =
                input.nextInt();

        input.nextLine();


        for (int i = 1;
             i <= numberOfCourses;
             i++) {

            System.out.print(
                    "Enter completed course #"
                    + i
                    + ": "
            );

            String courseCode =
                    input.nextLine();

            student.addCompletedCourse(
                    courseCode
            );
        }


        // STUDENT INFORMATION
        System.out.println();

        System.out.println(
                "STUDENT INFORMATION"
        );

        System.out.println(
                "===================="
        );

        System.out.println(
                "Student: "
                + student.getName()
        );

        System.out.println(
                "Degree Level: "
                + student.getDegreeLevel()
        );

        System.out.println(
                "College: "
                + student
                        .getCollege()
                        .getName()
        );

        System.out.println(
                "Major / Program: "
                + student
                        .getMajor()
                        .getName()
        );

        System.out.println(
                "Catalog Year: "
                + student.getCatalogYear()
        );


        // COMPLETED COURSES
        System.out.println();

        System.out.println(
                "COMPLETED COURSES"
        );

        System.out.println(
                "================="
        );


        if (student
                .getCompletedCourses()
                .isEmpty()) {

            System.out.println(
                    "No completed courses."
            );

        } else {

            for (String course :
                    student
                            .getCompletedCourses()) {

                System.out.println(
                        "- " + course
                );
            }
        }


        // LOAD DEGREE REQUIREMENTS
        DegreeData degreeData =
                new DegreeData();

        DegreeRequirements requirements =
                degreeData.getRequirements(
                        student
                );


        // CHECK DETAILED REQUIREMENTS
        if (requirements
                .getMajorCourses()
                .isEmpty()) {

            System.out.println();

            System.out.println(
                    "DEGREE REQUIREMENTS"
            );

            System.out.println(
                    "=============================="
            );

            System.out.println(
                    "Program found in the national "
                    + "college database."
            );

            System.out.println(
                    "Detailed course requirements "
                    + "are not available yet for:"
            );

            System.out.println(
                    selectedCollege.getName()
                    + " - "
                    + selectedMajor.getName()
            );

        } else {

            DegreePlanner planner =
                    new DegreePlanner();


            // DEGREE PROGRESS
            planner.showDegreeProgress(
                    student,
                    requirements
            );


            // REMAINING MAJOR COURSES
            planner.showRemainingMajorCourses(
                    student,
                    requirements
            );


            // REMAINING GE AREAS
            if (student
                    .getDegreeLevel()
                    .equals("Bachelor's")) {

                planner.showRemainingGEAreas(
                        student,
                        requirements
                );
            }


            // REMAINING UNIVERSITY REQUIREMENTS
            planner.showRemainingUniversityAreas(
                    student,
                    requirements
            );


            // AVAILABLE NEXT COURSES
            planner.showAvailableCourses(
                    student,
                    requirements
            );


            // SMART SEMESTER RECOMMENDATION
            planner.showRecommendedSemester(
                    student,
                    requirements
            );
        }


        input.close();
    }
}