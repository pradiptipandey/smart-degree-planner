import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class ProgramDatabase {

    private String fileName;

    public ProgramDatabase() {
        fileName = "programs.csv";
    }


    // Get programs for selected college and degree level
    public ArrayList<Major> getPrograms(
            String collegeName,
            String degreeLevel) {

        ArrayList<Major> programs =
                new ArrayList<Major>();

        HashSet<String> addedPrograms =
                new HashSet<String>();


        // FIRST:
        // Add programs that our planner directly supports
        addVerifiedPrograms(
                collegeName,
                degreeLevel,
                programs,
                addedPrograms
        );


        // SECOND:
        // Add programs from national dataset
        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(fileName)
                    );

            String line;

            // Skip header
            reader.readLine();


            while ((line = reader.readLine()) != null) {

                String[] data =
                        parseCSVLine(line);

                if (data.length >= 6) {

                    String fileCollegeName =
                            data[1].trim();

                    String programName =
                            cleanProgramName(
                                    data[3].trim()
                            );

                    String credentialName =
                            data[5].trim();


                    if (fileCollegeName.equalsIgnoreCase(
                            collegeName)) {

                        boolean correctDegree =
                                matchesDegreeLevel(
                                        credentialName,
                                        degreeLevel
                                );


                        if (correctDegree
                                && !programName.isEmpty()) {

                            String programKey =
                                    programName
                                            .toLowerCase();


                            if (!addedPrograms.contains(
                                    programKey)) {

                                programs.add(
                                        new Major(
                                                programName
                                        )
                                );

                                addedPrograms.add(
                                        programKey
                                );
                            }
                        }
                    }
                }
            }


            reader.close();


        } catch (IOException e) {

            System.out.println(
                    "ERROR: Could not load programs.csv"
            );

            System.out.println(
                    "Make sure programs.csv is in "
                    + "the SmartDegreePlanner folder."
            );
        }


        return programs;
    }


    // Programs we have directly verified / support
    private void addVerifiedPrograms(
            String collegeName,
            String degreeLevel,
            ArrayList<Major> programs,
            HashSet<String> addedPrograms) {


        // SJSU BACHELOR'S PROGRAMS
        if (collegeName.equalsIgnoreCase(
                "San Jose State University")
                &&
                degreeLevel.equals(
                        "Bachelor's")) {

            addProgram(
                    "Data Science",
                    programs,
                    addedPrograms
            );

            addProgram(
                    "Computer Science",
                    programs,
                    addedPrograms
            );

            addProgram(
                    "Software Engineering",
                    programs,
                    addedPrograms
            );
        }


        // UC DAVIS BACHELOR'S PROGRAMS
        if ((collegeName.equalsIgnoreCase(
                "University of California-Davis")
                ||
                collegeName.equalsIgnoreCase(
                        "UC Davis"))
                &&
                degreeLevel.equals(
                        "Bachelor's")) {

            addProgram(
                    "Data Science",
                    programs,
                    addedPrograms
            );

            addProgram(
                    "Computer Science",
                    programs,
                    addedPrograms
            );

            addProgram(
                    "Statistics",
                    programs,
                    addedPrograms
            );
        }


        // DE ANZA PROGRAMS
        if (collegeName.equalsIgnoreCase(
                "De Anza College")
                &&
                degreeLevel.equals(
                        "Bachelor's")) {

            addProgram(
                    "Computer Science",
                    programs,
                    addedPrograms
            );

            addProgram(
                    "Engineering",
                    programs,
                    addedPrograms
            );
        }
    }


    // Add program without duplicates
    private void addProgram(
            String programName,
            ArrayList<Major> programs,
            HashSet<String> addedPrograms) {

        String key =
                programName.toLowerCase();


        if (!addedPrograms.contains(key)) {

            programs.add(
                    new Major(
                            programName
                    )
            );

            addedPrograms.add(
                    key
            );
        }
    }


    // Remove unnecessary punctuation
    private String cleanProgramName(
            String programName) {

        programName =
                programName.trim();


        while (programName.endsWith(".")
                ||
                programName.endsWith(";")
                ||
                programName.endsWith(",")) {

            programName =
                    programName.substring(
                            0,
                            programName.length() - 1
                    ).trim();
        }


        return programName;
    }


    // Match Bachelor's or Master's
    private boolean matchesDegreeLevel(
            String credentialName,
            String degreeLevel) {

        String credential =
                credentialName
                        .toLowerCase();


        if (degreeLevel.equals(
                "Bachelor's")) {

            return credential.contains(
                    "bachelor"
            );
        }


        if (degreeLevel.equals(
                "Master's")) {

            return credential.contains(
                    "master"
            );
        }


        return false;
    }


    // Parse CSV safely
    private String[] parseCSVLine(
            String line) {

        ArrayList<String> values =
                new ArrayList<String>();

        StringBuilder current =
                new StringBuilder();

        boolean insideQuotes = false;


        for (int i = 0;
             i < line.length();
             i++) {

            char character =
                    line.charAt(i);


            if (character == '"') {

                if (insideQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    current.append('"');
                    i++;

                } else {

                    insideQuotes =
                            !insideQuotes;
                }

            } else if (character == ','
                    && !insideQuotes) {

                values.add(
                        current.toString()
                );

                current.setLength(0);

            } else {

                current.append(
                        character
                );
            }
        }


        values.add(
                current.toString()
        );


        return values.toArray(
                new String[0]
        );
    }
}