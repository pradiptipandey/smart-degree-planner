// ========================================
// SMART DEGREE PLANNER
// COMPLETE script.js
// ========================================


// ========================================
// SUPABASE CONNECTION
// ========================================

const SUPABASE_URL =
    "https://zuuyfcglxvozixbaaayk.supabase.co";

const SUPABASE_PUBLISHABLE_KEY =
    "sb_publishable_eGJmMgXqM1B5Ocd2Ch6_cQ_SoE2f9bT";

const supabaseClient =
    window.supabase.createClient(
        SUPABASE_URL,
        SUPABASE_PUBLISHABLE_KEY
    );


// ========================================
// VARIABLES
// ========================================

let completedCourses = [];

let selectedCollege = null;
let selectedMajor = null;


// ========================================
// PAGE ELEMENTS
// ========================================

const studentName =
    document.getElementById("studentName");

const degreeLevel =
    document.getElementById("degreeLevel");

const collegeSearch =
    document.getElementById("collegeSearch");

const collegeResults =
    document.getElementById("collegeResults");

const majorSearch =
    document.getElementById("majorSearch");

const majorResults =
    document.getElementById("majorResults");

const catalogYear =
    document.getElementById("catalogYear");

const courseInput =
    document.getElementById("courseInput");

const addCourseButton =
    document.getElementById("addCourseButton");

const courseList =
    document.getElementById("courseList");

const createPlanButton =
    document.getElementById("createPlanButton");

const formMessage =
    document.getElementById("formMessage");


// ========================================
// COLLEGE SEARCH
// ========================================

let collegeSearchTimer;

collegeSearch.addEventListener(
    "input",
    function() {

        clearTimeout(collegeSearchTimer);

        selectedCollege = null;
        selectedMajor = null;

        majorSearch.value = "";

        majorResults.innerHTML = "";
        majorResults.style.display = "none";

        const searchText =
            collegeSearch.value.trim();

        if (searchText.length < 2) {

            collegeResults.innerHTML = "";
            collegeResults.style.display = "none";

            return;
        }

        collegeSearchTimer =
            setTimeout(
                function() {

                    searchColleges(searchText);

                },
                300
            );
    }
);


async function searchColleges(searchText) {

    collegeResults.innerHTML =
        '<div class="search-result-item">Searching...</div>';

    collegeResults.style.display =
        "block";

    const { data, error } =
        await supabaseClient
            .from("colleges")
            .select(
                "college_id, college_name, city, state"
            )
            .ilike(
                "college_name",
                "%" + searchText + "%"
            )
            .order(
                "college_name",
                { ascending: true }
            )
            .limit(15);

    if (error) {

        console.error(
            "College search error:",
            error
        );

        collegeResults.innerHTML =
            '<div class="search-result-item">Unable to search colleges.</div>';

        return;
    }

    collegeResults.innerHTML = "";

    if (!data || data.length === 0) {

        collegeResults.innerHTML =
            '<div class="search-result-item">No colleges found.</div>';

        return;
    }

    data.forEach(
        function(college) {

            const item =
                document.createElement("div");

            item.className =
                "search-result-item";

            let location = "";

            if (college.city) {

                location =
                    college.city;
            }

            if (college.state) {

                if (location !== "") {

                    location += ", ";
                }

                location +=
                    college.state;
            }

            item.textContent =
                college.college_name
                +
                (
                    location !== ""
                        ? " — " + location
                        : ""
                );

            item.addEventListener(
                "click",
                function() {

                    selectedCollege =
                        college;

                    selectedMajor =
                        null;

                    collegeSearch.value =
                        college.college_name;

                    collegeResults.innerHTML =
                        "";

                    collegeResults.style.display =
                        "none";

                    majorSearch.value =
                        "";

                    formMessage.textContent =
                        "";

                    majorSearch.focus();
                }
            );

            collegeResults.appendChild(
                item
            );
        }
    );
}


// ========================================
// MAJOR SEARCH
// ========================================

let majorSearchTimer;

majorSearch.addEventListener(
    "input",
    function() {

        clearTimeout(majorSearchTimer);

        selectedMajor = null;

        const searchText =
            majorSearch.value.trim();

        if (!selectedCollege) {

            majorResults.innerHTML =
                '<div class="search-result-item">Select a college first.</div>';

            majorResults.style.display =
                "block";

            return;
        }

        if (searchText.length < 2) {

            majorResults.innerHTML =
                "";

            majorResults.style.display =
                "none";

            return;
        }

        majorSearchTimer =
            setTimeout(
                function() {

                    searchMajors(searchText);

                },
                300
            );
    }
);


async function searchMajors(searchText) {

    majorResults.innerHTML =
        '<div class="search-result-item">Searching...</div>';

    majorResults.style.display =
        "block";

    let query =
        supabaseClient
            .from("programs")
            .select(
                "college_id, program_name, credential_level, credential_name"
            )
            .eq(
                "college_id",
                selectedCollege.college_id
            )
            .ilike(
                "program_name",
                "%" + searchText + "%"
            );


    if (degreeLevel.value === "bachelors") {

        query =
            query.eq(
                "credential_level",
                3
            );

    } else if (
        degreeLevel.value === "masters"
    ) {

        query =
            query.eq(
                "credential_level",
                5
            );
    }


    const { data, error } =
        await query
            .order(
                "program_name",
                { ascending: true }
            )
            .limit(25);


    if (error) {

        console.error(
            "Major search error:",
            error
        );

        majorResults.innerHTML =
            '<div class="search-result-item">Unable to search programs.</div>';

        return;
    }


    majorResults.innerHTML =
        "";


    if (!data || data.length === 0) {

        majorResults.innerHTML =
            '<div class="search-result-item">No matching programs found.</div>';

        return;
    }


    const seenPrograms =
        new Set();


    data.forEach(
        function(program) {

            const programName =
                program.program_name.trim();

            const normalizedName =
                programName.toLowerCase();


            if (
                seenPrograms.has(
                    normalizedName
                )
            ) {

                return;
            }


            seenPrograms.add(
                normalizedName
            );


            const item =
                document.createElement(
                    "div"
                );

            item.className =
                "search-result-item";

            item.textContent =
                programName;


            item.addEventListener(
                "click",
                function() {

                    selectedMajor =
                        program;

                    majorSearch.value =
                        programName;

                    majorResults.innerHTML =
                        "";

                    majorResults.style.display =
                        "none";

                    formMessage.textContent =
                        "";
                }
            );


            majorResults.appendChild(
                item
            );
        }
    );
}


// ========================================
// DEGREE LEVEL CHANGE
// ========================================

degreeLevel.addEventListener(
    "change",
    function() {

        selectedMajor = null;

        majorSearch.value = "";

        majorResults.innerHTML = "";

        majorResults.style.display =
            "none";
    }
);


// ========================================
// FORMAT COURSE CODE
// ========================================

function formatCourseCode(course) {

    if (!course) {

        return "";
    }

    course =
        course
            .trim()
            .toUpperCase()
            .replace(/\s+/g, "");

    return course.replace(
        /^([A-Z]+)([0-9]+.*)$/,
        "$1 $2"
    );
}


// ========================================
// ADD COURSE
// ========================================

function addCourse() {

    const course =
        formatCourseCode(
            courseInput.value
        );


    if (course === "") {

        formMessage.textContent =
            "Enter a course first.";

        return;
    }


    if (
        completedCourses.includes(
            course
        )
    ) {

        formMessage.textContent =
            course
            + " is already added.";

        courseInput.value = "";

        return;
    }


    completedCourses.push(
        course
    );

    courseInput.value =
        "";

    formMessage.textContent =
        "";

    displayCourses();
}


// ========================================
// DISPLAY COMPLETED COURSES
// ========================================

function displayCourses() {

    courseList.innerHTML =
        "";


    completedCourses.forEach(
        function(course) {

            const tag =
                document.createElement(
                    "div"
                );

            tag.className =
                "course-tag";


            const text =
                document.createElement(
                    "span"
                );

            text.textContent =
                course;


            const removeButton =
                document.createElement(
                    "button"
                );

            removeButton.type =
                "button";

            removeButton.textContent =
                "×";


            removeButton.addEventListener(
                "click",
                function() {

                    removeCourse(
                        course
                    );
                }
            );


            tag.appendChild(
                text
            );

            tag.appendChild(
                removeButton
            );

            courseList.appendChild(
                tag
            );
        }
    );
}


// ========================================
// REMOVE COURSE
// ========================================

function removeCourse(course) {

    completedCourses =
        completedCourses.filter(
            function(item) {

                return item !== course;
            }
        );

    displayCourses();

    formMessage.textContent =
        "";
}


// ========================================
// COURSE INPUT BUTTONS
// ========================================

addCourseButton.addEventListener(
    "click",
    addCourse
);


courseInput.addEventListener(
    "keydown",
    function(event) {

        if (event.key === "Enter") {

            event.preventDefault();

            addCourse();
        }
    }
);


// ========================================
// SJSU DATA SCIENCE
// ========================================
//
// Based on the requirements currently
// being implemented in this project.
//
// The student's official SJSU MyProgress
// remains the authoritative degree audit.
// ========================================

const sjsuDataScience = {

    majorCourses: [

        {
            code: "MATH 30",
            name: "Calculus I",
            units: 3,
            prerequisites: []
        },

        {
            code: "MATH 31",
            name: "Calculus II",
            units: 4,
            prerequisites: [
                "MATH 30"
            ]
        },

        {
            code: "MATH 39",
            name: "Linear Algebra I",
            units: 3,
            prerequisites: []
        },

        {
            code: "MATH 42",
            name: "Discrete Mathematics",
            units: 3,
            prerequisites: []
        },

        {
            code: "MATH 161A",
            name:
                "Applied Probability and Statistics I",
            units: 3,
            prerequisites: []
        },

        {
            code: "MATH 167R",
            name: "R Programming",
            units: 3,
            prerequisites: []
        },

        {
            code: "PHIL 133",
            name: "Ethics in Science",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 22A",
            name: "Python Programming",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 46A",
            name:
                "Introduction to Programming",
            units: 4,
            prerequisites: []
        },

        {
            code: "CS 46B",
            name:
                "Introduction to Data Structures",
            units: 4,
            prerequisites: [
                "CS 46A"
            ]
        },

        {
            code: "CS 100W",
            name:
                "Writing Workshop",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 131",
            name:
                "Processing Big Data",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 133",
            name:
                "Data Visualization",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 146",
            name:
                "Data Structures and Algorithms",
            units: 3,
            prerequisites: [
                "CS 46B"
            ]
        },

        {
            code: "CS 156",
            name:
                "Introduction to Artificial Intelligence",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 157A",
            name:
                "Introduction to Database Management Systems",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 163",
            name:
                "Data Science Project",
            units: 3,
            prerequisites: []
        },

        {
            code: "CS 171",
            name:
                "Introduction to Machine Learning",
            units: 3,
            prerequisites: []
        }
    ],


    geAreas: [

    {
        name: "Area 1A - Written Communication",
        courses: [
            "AREA 1A",
            "ENGL 1A"
        ]
    },

    {
        name: "Area 1B - Critical Thinking and Writing",
        courses: [
            "AREA 1B"
        ]
    },

    {
        name: "Area 1C - Oral Communication",
        courses: [
            "AREA 1C",
            "COMM 20"
        ]
    },

    {
        name: "Area 2 - Mathematical Concepts",
        courses: [
            "AREA 2",
            "MATH 19",
            "MATH 30"
        ]
    },

    {
        name: "Area 3A - Arts",
        courses: [
            "AREA 3A",
            "TA 5"
        ]
    },

    {
        name: "Area 3B - Humanities",
        courses: [
            "AREA 3B",
            "AMS 10"
        ]
    },

    {
        name: "Area 4 - Social and Behavioral Sciences",
        courses: [
            "AREA 4",
            "ECON 1A",
            "ECON 1B",
            "POLS 15"
        ]
    },

    {
        name: "Area 5A - Physical Science",
        courses: [
            "AREA 5A",
            "CHE 1"
        ]
    },

    {
        name: "Area 5B - Biological Science",
        courses: [
            "AREA 5B",
            "BIOL 10"
        ]
    },

    {
        name: "Area 5C - Laboratory",
        courses: [
            "AREA 5C",
            "CHE 1"
        ]
    },

    {
        name: "Area 6 - Ethnic Studies",
        courses: [
            "AREA 6",
            "AAS 1"
        ]
    }
]
};


// ========================================
// CHECK PREREQUISITES
// ========================================

function canTakeCourse(course) {

    return course.prerequisites.every(
        function(prerequisite) {

            return completedCourses.includes(
                prerequisite
            );
        }
    );
}


// ========================================
// CREATE DEGREE PLAN
// ========================================

createPlanButton.addEventListener(
    "click",
    function() {

        formMessage.textContent =
            "";


        if (
            studentName.value.trim()
            === ""
        ) {

            formMessage.textContent =
                "Please enter your name.";

            return;
        }


        if (
            degreeLevel.value === ""
        ) {

            formMessage.textContent =
                "Please select your degree level.";

            return;
        }


        if (!selectedCollege) {

            formMessage.textContent =
                "Please select your college from the search results.";

            collegeSearch.focus();

            return;
        }


        if (!selectedMajor) {

            formMessage.textContent =
                "Please select your major from the search results.";

            majorSearch.focus();

            return;
        }


        if (
            catalogYear.value === ""
        ) {

            formMessage.textContent =
                "Please select your catalog year.";

            return;
        }


        const isSJSU =
            Number(
                selectedCollege.college_id
            )
            === 122755;


        const isDataScience =
            selectedMajor
                .program_name
                .trim()
                .toLowerCase()
            === "data science";


        const isBachelors =
            degreeLevel.value
            === "bachelors";


        if (
            isSJSU
            &&
            isDataScience
            &&
            isBachelors
        ) {

            createSJSUDataSciencePlan();

        } else {

            showUnsupportedProgram();
        }
    }
);


// ========================================
// CREATE SJSU DATA SCIENCE PLAN
// ========================================

function createSJSUDataSciencePlan() {

    const requirements =
        sjsuDataScience;


    // ====================================
    // MAJOR PROGRESS
    // ====================================

    const completedMajorCourses =
        requirements.majorCourses.filter(
            function(course) {

                return completedCourses.includes(
                    course.code
                );
            }
        );


    const majorPercentage =
        Math.round(
            (
                completedMajorCourses.length
                /
                requirements.majorCourses.length
            )
            * 100
        );


    // ====================================
    // GE PROGRESS
    // ====================================

    const completedGE =
        requirements.geAreas.filter(
            function(area) {

                return area.courses.some(
                    function(course) {

                        return completedCourses.includes(
                            course
                        );
                    }
                );
            }
        );


    const gePercentage =
        Math.round(
            (
                completedGE.length
                /
                requirements.geAreas.length
            )
            * 100
        );


    // ====================================
    // REMAINING MAJOR
    // ====================================

    const remainingMajor =
        requirements.majorCourses.filter(
            function(course) {

                return !completedCourses.includes(
                    course.code
                );
            }
        );


    // ====================================
    // AVAILABLE NEXT COURSES
    // ====================================

    const availableCourses =
        remainingMajor.filter(
            function(course) {

                return canTakeCourse(
                    course
                );
            }
        );


    // ====================================
    // RECOMMENDED NEXT SEMESTER
    // ====================================

    const recommendedCourses =
        [];

    let recommendedUnits =
        0;


    availableCourses.forEach(
        function(course) {

            if (
                recommendedUnits
                + course.units
                <= 15
            ) {

                recommendedCourses.push(
                    course
                );

                recommendedUnits +=
                    course.units;
            }
        }
    );


    // ====================================
    // REMAINING GE
    // ====================================

    const remainingGE =
        requirements.geAreas.filter(
            function(area) {

                return !area.courses.some(
                    function(course) {

                        return completedCourses.includes(
                            course
                        );
                    }
                );
            }
        );


    displayResults(
        majorPercentage,
        gePercentage,
        remainingMajor,
        remainingGE,
        recommendedCourses,
        recommendedUnits
    );
}


// ========================================
// DISPLAY RESULTS
// ========================================

function displayResults(
    majorPercentage,
    gePercentage,
    remainingMajor,
    remainingGE,
    recommendedCourses,
    recommendedUnits
) {

    // ====================================
    // MAJOR PROGRESS
    // ====================================

    document.getElementById(
        "majorProgress"
    ).textContent =
        majorPercentage + "%";


    document.getElementById(
        "majorProgressBar"
    ).style.width =
        majorPercentage + "%";


    // ====================================
    // GE PROGRESS
    // ====================================

    document.getElementById(
        "geProgress"
    ).textContent =
        gePercentage + "%";


    document.getElementById(
        "geProgressBar"
    ).style.width =
        gePercentage + "%";


    // ====================================
    // REMAINING MAJOR COURSES
    // ====================================

    const remainingMajorContainer =
        document.getElementById(
            "remainingMajorCourses"
        );

    remainingMajorContainer.innerHTML =
        "";


    if (
        remainingMajor.length === 0
    ) {

        remainingMajorContainer.innerHTML =
            "<p>All tracked major requirements completed!</p>";

    } else {

        const majorList =
            document.createElement(
                "ul"
            );

        majorList.className =
            "result-list";


        remainingMajor.forEach(
            function(course) {

                const item =
                    document.createElement(
                        "li"
                    );

                item.textContent =
                    course.code
                    + " - "
                    + course.name;

                majorList.appendChild(
                    item
                );
            }
        );


        remainingMajorContainer.appendChild(
            majorList
        );
    }


    // ====================================
    // REMAINING GE
    // ====================================

    const geContainer =
        document.getElementById(
            "remainingGE"
        );

    geContainer.innerHTML =
        "";


    if (
        remainingGE.length === 0
    ) {

        geContainer.innerHTML =
            "<p>All tracked GE areas completed!</p>";

    } else {

        const geList =
            document.createElement(
                "ul"
            );

        geList.className =
            "result-list";


        remainingGE.forEach(
            function(area) {

                const item =
                    document.createElement(
                        "li"
                    );

                item.textContent =
                    area.name;

                geList.appendChild(
                    item
                );
            }
        );


        geContainer.appendChild(
            geList
        );
    }


    // ====================================
    // RECOMMENDED COURSES
    // ====================================

    const recommendedContainer =
        document.getElementById(
            "recommendedCourses"
        );

    recommendedContainer.innerHTML =
        "";


    if (
        recommendedCourses.length
        === 0
    ) {

        recommendedContainer.innerHTML =
            "<p>No tracked major courses are currently available to recommend.</p>";

    } else {

        const recommendedList =
            document.createElement(
                "ul"
            );

        recommendedList.className =
            "result-list";


        recommendedCourses.forEach(
            function(course) {

                const item =
                    document.createElement(
                        "li"
                    );

                item.textContent =
                    course.code
                    + " - "
                    + course.name
                    + " ("
                    + course.units
                    + " units)";

                recommendedList.appendChild(
                    item
                );
            }
        );


        recommendedContainer.appendChild(
            recommendedList
        );


        const units =
            document.createElement(
                "p"
            );

        units.style.marginTop =
            "15px";

        units.style.fontWeight =
            "bold";

        units.textContent =
            "Recommended Major Units: "
            + recommendedUnits;


        recommendedContainer.appendChild(
            units
        );


        if (
            recommendedUnits < 12
        ) {

            const tip =
                document.createElement(
                    "p"
                );

            tip.style.marginTop =
                "8px";

            tip.textContent =
                "You may have room for GE or university requirement courses.";

            recommendedContainer.appendChild(
                tip
            );
        }
    }


    formMessage.textContent =
        "Degree plan created!";


    document.getElementById(
        "results"
    ).scrollIntoView({
        behavior: "smooth"
    });
}


// ========================================
// PROGRAM FOUND BUT DETAILED REQUIREMENTS
// NOT YET SUPPORTED
// ========================================

function showUnsupportedProgram() {

    document.getElementById(
        "majorProgress"
    ).textContent =
        "—";

    document.getElementById(
        "majorProgressBar"
    ).style.width =
        "0%";


    document.getElementById(
        "geProgress"
    ).textContent =
        "—";

    document.getElementById(
        "geProgressBar"
    ).style.width =
        "0%";


    document.getElementById(
        "recommendedCourses"
    ).innerHTML =
        "<p>This college and program were found in the national database, but detailed degree requirements have not been added yet.</p>";


    document.getElementById(
        "remainingMajorCourses"
    ).innerHTML =
        "<p>Detailed major requirements are not available yet for this program.</p>";


    document.getElementById(
        "remainingGE"
    ).innerHTML =
        "<p>Detailed GE tracking is not available yet for this program.</p>";


    formMessage.textContent =
        "Program found. Detailed degree requirements are not available yet.";


    document.getElementById(
        "results"
    ).scrollIntoView({
        behavior: "smooth"
    });
}


// ========================================
// CLOSE SEARCH DROPDOWNS
// ========================================

document.addEventListener(
    "click",
    function(event) {

        if (
            !collegeSearch.contains(
                event.target
            )
            &&
            !collegeResults.contains(
                event.target
            )
        ) {

            collegeResults.style.display =
                "none";
        }


        if (
            !majorSearch.contains(
                event.target
            )
            &&
            !majorResults.contains(
                event.target
            )
        ) {

            majorResults.style.display =
                "none";
        }
    }
);