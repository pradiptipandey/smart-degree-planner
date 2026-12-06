import java.util.ArrayList;

public class DegreeData {

    private ArrayList<ProgramRequirements> programs;


    public DegreeData() {

        programs =
                new ArrayList<ProgramRequirements>();

        createPrograms();
    }


    // =========================
    // CREATE PROGRAMS
    // =========================

    private void createPrograms() {

        createSJSUDataScience();
    }


    // =========================
    // SJSU DATA SCIENCE
    // 2026-2027
    // =========================

    private void createSJSUDataScience() {

        College sjsu =
                new College(
                        "San Jose State University"
                );


        Major dataScience =
                new Major(
                        "Data Science"
                );


        ProgramRequirements program =
                new ProgramRequirements(
                        sjsu,
                        dataScience,
                        "Bachelor's",
                        "2026-2027"
                );


        DegreeRequirements requirements =
                program.getRequirements();


        // =========================
        // MAJOR COURSES
        // =========================

        Course math30 =
                new Course(
                        "MATH 30",
                        "Calculus I",
                        3
                );


        Course math31 =
                new Course(
                        "MATH 31",
                        "Calculus II",
                        4
                );


        Course math42 =
                new Course(
                        "MATH 42",
                        "Discrete Mathematics",
                        3
                );


        Course cs46a =
                new Course(
                        "CS 46A",
                        "Introduction to Programming",
                        4
                );


        Course cs46b =
                new Course(
                        "CS 46B",
                        "Introduction to Data Structures",
                        4
                );


        // =========================
        // PREREQUISITES
        // =========================

        math31.addPrerequisite(
                "MATH 30"
        );


        cs46b.addPrerequisite(
                "CS 46A"
        );


        // =========================
        // ADD MAJOR REQUIREMENTS
        // =========================

        requirements.addMajorCourse(
                math30
        );

        requirements.addMajorCourse(
                math31
        );

        requirements.addMajorCourse(
                math42
        );

        requirements.addMajorCourse(
                cs46a
        );

        requirements.addMajorCourse(
                cs46b
        );


        // =========================
        // GENERAL EDUCATION
        // =========================


        // AREA 1A
        // English Composition

        RequirementArea area1A =
                new RequirementArea(
                        "Area 1A - English Composition"
                );

        area1A.addCourseOption(
                "ENGL 1A"
        );

        requirements.addGEArea(
                area1A
        );


        // AREA 1B
        // Critical Thinking

        RequirementArea area1B =
                new RequirementArea(
                        "Area 1B - Critical Thinking"
                );

        requirements.addGEArea(
                area1B
        );


        // AREA 1C
        // Oral Communication

        RequirementArea area1C =
                new RequirementArea(
                        "Area 1C - Oral Communication"
                );

        area1C.addCourseOption(
                "COMM 20"
        );

        requirements.addGEArea(
                area1C
        );


        // AREA 2
        // Mathematical Concepts
        // MATH 30 can satisfy this area

        RequirementArea area2 =
                new RequirementArea(
                        "Area 2 - Mathematical Concepts"
                );

        area2.addCourseOption(
                "MATH 30"
        );

        requirements.addGEArea(
                area2
        );


        // AREA 3A
        // Arts

        RequirementArea area3A =
                new RequirementArea(
                        "Area 3A - Arts"
                );

        requirements.addGEArea(
                area3A
        );


        // AREA 3B
        // Humanities

        RequirementArea area3B =
                new RequirementArea(
                        "Area 3B - Humanities"
                );

        requirements.addGEArea(
                area3B
        );


        // AREA 4
        // Social and Behavioral Sciences

        RequirementArea area4 =
                new RequirementArea(
                        "Area 4 - Social and Behavioral Sciences"
                );

        requirements.addGEArea(
                area4
        );


        // AREA 5A
        // Physical Science

        RequirementArea area5A =
                new RequirementArea(
                        "Area 5A - Physical Science"
                );

        requirements.addGEArea(
                area5A
        );


        // AREA 5B
        // Biological Science

        RequirementArea area5B =
                new RequirementArea(
                        "Area 5B - Biological Science"
                );

        requirements.addGEArea(
                area5B
        );


        // AREA 5C
        // Laboratory

        RequirementArea area5C =
                new RequirementArea(
                        "Area 5C - Laboratory"
                );

        requirements.addGEArea(
                area5C
        );


        // AREA 6
        // Ethnic Studies

        RequirementArea area6 =
                new RequirementArea(
                        "Area 6 - Ethnic Studies"
                );

        requirements.addGEArea(
                area6
        );


        // =========================
        // UNIVERSITY REQUIREMENTS
        // =========================

        RequirementArea upperDivisionGE =
                new RequirementArea(
                        "Upper-Division General Education"
                );

        requirements.addUniversityArea(
                upperDivisionGE
        );


        // =========================
        // ADD PROGRAM TO DATABASE
        // =========================

        programs.add(
                program
        );
    }


    // =========================
    // FIND REQUIREMENTS
    // =========================

    public DegreeRequirements getRequirements(
            Student student) {

        for (ProgramRequirements program :
                programs) {

            if (program.matches(
                    student)) {

                return program
                        .getRequirements();
            }
        }


        // Program exists nationally,
        // but detailed requirements
        // are not available yet.

        return new DegreeRequirements();
    }
}