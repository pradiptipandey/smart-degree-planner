import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class CollegeDatabase {

    private ArrayList<College> colleges;
    private HashMap<String, String> aliases;

    public CollegeDatabase() {

        colleges = new ArrayList<College>();
        aliases = new HashMap<String, String>();

        loadAliases();
        loadCollegesFromFile();
    }


    // Common college abbreviations and nicknames
    private void loadAliases() {

        aliases.put(
                "sjsu",
                "san jose state university"
        );

        aliases.put(
                "ucla",
                "university of california-los angeles"
        );

        aliases.put(
                "uc la",
                "university of california-los angeles"
        );

        aliases.put(
                "uc davis",
                "university of california-davis"
        );

        aliases.put(
                "ucd",
                "university of california-davis"
        );

        aliases.put(
                "uc berkeley",
                "university of california-berkeley"
        );

        aliases.put(
                "berkeley",
                "university of california-berkeley"
        );

        aliases.put(
                "cal",
                "university of california-berkeley"
        );

        aliases.put(
                "sac state",
                "california state university-sacramento"
        );

        aliases.put(
                "csus",
                "california state university-sacramento"
        );

        aliases.put(
                "stanford",
                "stanford university"
        );

        aliases.put(
                "harvard",
                "harvard university"
        );
    }


    // Load colleges from CSV
    private void loadCollegesFromFile() {

        String fileName = "colleges.csv";

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(fileName)
                    );

            String line;

            // Skip CSV header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data =
                        parseCSVLine(line);

                if (data.length >= 4) {

                    String collegeName =
                            data[1].trim();

                    if (!collegeName.isEmpty()) {

                        College college =
                                new College(
                                        collegeName
                                );

                        addKnownMajors(
                                college
                        );

                        colleges.add(
                                college
                        );
                    }
                }
            }

            reader.close();

            System.out.println(
                    "College database loaded: "
                    + colleges.size()
                    + " institutions."
            );

        } catch (IOException e) {

            System.out.println(
                    "ERROR: Could not load colleges.csv"
            );

            System.out.println(
                    "Make sure colleges.csv is in "
                    + "the SmartDegreePlanner folder."
            );
        }
    }


    // Parse CSV correctly when names contain commas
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

                // Handle double quotes inside CSV values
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


    // Add majors currently supported by DegreeData
    private void addKnownMajors(
            College college) {

        String collegeName =
                college
                        .getName()
                        .toLowerCase();


        // SAN JOSE STATE UNIVERSITY
        if (collegeName.equals(
                "san jose state university")) {

            college.addMajor(
                    new Major(
                            "Data Science"
                    )
            );

            college.addMajor(
                    new Major(
                            "Computer Science"
                    )
            );

            college.addMajor(
                    new Major(
                            "Software Engineering"
                    )
            );
        }


        // UC DAVIS
        else if (collegeName.equals(
                "university of california-davis")
                ||
                collegeName.equals(
                        "uc davis")) {

            college.addMajor(
                    new Major(
                            "Data Science"
                    )
            );

            college.addMajor(
                    new Major(
                            "Computer Science"
                    )
            );

            college.addMajor(
                    new Major(
                            "Statistics"
                    )
            );
        }


        // DE ANZA COLLEGE
        else if (collegeName.equals(
                "de anza college")) {

            college.addMajor(
                    new Major(
                            "Computer Science"
                    )
            );

            college.addMajor(
                    new Major(
                            "Engineering"
                    )
            );
        }
    }


    // Search colleges
    public ArrayList<College> searchColleges(
            String searchText) {

        ArrayList<College> matches =
                new ArrayList<College>();


        String search =
                searchText
                        .trim()
                        .toLowerCase();


        // Check aliases first
        if (aliases.containsKey(search)) {

            search =
                    aliases.get(search);
        }


        // Normal search
        for (College college :
                colleges) {

            String collegeName =
                    college
                            .getName()
                            .toLowerCase();


            if (collegeName.contains(
                    search)) {

                matches.add(
                        college
                );
            }
        }


        // If normal search found something,
        // return those results
        if (!matches.isEmpty()) {

            return matches;
        }


        // Otherwise try fuzzy search
        return fuzzySearch(search);
    }


    // Find similar college names for misspellings
    private ArrayList<College> fuzzySearch(
            String search) {

        ArrayList<College> matches =
                new ArrayList<College>();


        int bestDistance =
                Integer.MAX_VALUE;


        for (College college :
                colleges) {

            String collegeName =
                    college
                            .getName()
                            .toLowerCase();


            int distance =
                    getSearchDistance(
                            search,
                            collegeName
                    );


            if (distance < bestDistance) {

                matches.clear();

                matches.add(
                        college
                );

                bestDistance =
                        distance;

            } else if (distance
                    == bestDistance) {

                matches.add(
                        college
                );
            }
        }


        // Avoid showing completely unrelated colleges
        int allowedDistance =
                Math.max(
                        2,
                        search.length() / 3
                );


        if (bestDistance
                > allowedDistance) {

            matches.clear();
        }


        return matches;
    }


    // Compare search text with college names
    private int getSearchDistance(
            String search,
            String collegeName) {

        String[] words =
                collegeName.split(
                        "[\\s\\-]+"
                );


        int bestDistance =
                levenshteinDistance(
                        search,
                        collegeName
                );


        // Also compare against individual words
        for (String word : words) {

            int distance =
                    levenshteinDistance(
                            search,
                            word
                    );


            if (distance
                    < bestDistance) {

                bestDistance =
                        distance;
            }
        }


        return bestDistance;
    }


    // Levenshtein distance
    // Measures spelling difference between two strings
    private int levenshteinDistance(
            String first,
            String second) {

        int[][] distance =
                new int[
                        first.length() + 1
                ][
                        second.length() + 1
                ];


        for (int i = 0;
             i <= first.length();
             i++) {

            distance[i][0] = i;
        }


        for (int j = 0;
             j <= second.length();
             j++) {

            distance[0][j] = j;
        }


        for (int i = 1;
             i <= first.length();
             i++) {

            for (int j = 1;
                 j <= second.length();
                 j++) {

                int cost;

                if (first.charAt(i - 1)
                        ==
                        second.charAt(j - 1)) {

                    cost = 0;

                } else {

                    cost = 1;
                }


                distance[i][j] =
                        Math.min(
                                Math.min(
                                        distance[i - 1][j] + 1,
                                        distance[i][j - 1] + 1
                                ),
                                distance[i - 1][j - 1]
                                        + cost
                        );
            }
        }


        return distance[
                first.length()
        ][
                second.length()
        ];
    }


    // Return all colleges
    public ArrayList<College>
            getColleges() {

        return colleges;
    }


    // Find exact college
    public College findCollege(
            String collegeName) {

        for (College college :
                colleges) {

            if (college
                    .getName()
                    .equalsIgnoreCase(
                            collegeName
                    )) {

                return college;
            }
        }


        return null;
    }


    // Display all colleges
    public void showAllColleges() {

        System.out.println();

        System.out.println(
                "AVAILABLE COLLEGES"
        );

        System.out.println(
                "=================="
        );


        for (int i = 0;
             i < colleges.size();
             i++) {

            System.out.println(
                    (i + 1)
                    + ". "
                    + colleges
                            .get(i)
                            .getName()
            );
        }
    }
}