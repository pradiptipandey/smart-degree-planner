public class ProgramRequirements {

    private College college;
    private Major major;
    private String degreeLevel;
    private String catalogYear;
    private DegreeRequirements requirements;

    public ProgramRequirements(
            College college,
            Major major,
            String degreeLevel,
            String catalogYear) {

        this.college = college;
        this.major = major;
        this.degreeLevel = degreeLevel;
        this.catalogYear = catalogYear;
        this.requirements = new DegreeRequirements();
    }

    public College getCollege() {
        return college;
    }

    public Major getMajor() {
        return major;
    }

    public String getDegreeLevel() {
        return degreeLevel;
    }

    public String getCatalogYear() {
        return catalogYear;
    }

    public DegreeRequirements getRequirements() {
        return requirements;
    }

    public boolean matches(Student student) {

        return college.getName().equals(
                    student.getCollege().getName())
                && major.getName().equals(
                    student.getMajor().getName())
                && degreeLevel.equals(
                    student.getDegreeLevel())
                && catalogYear.equals(
                    student.getCatalogYear());
    }
}