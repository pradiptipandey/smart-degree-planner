import java.util.ArrayList;

public class College {

    private String name;
    private ArrayList<Major> majors;

    public College(String name) {
        this.name = name;
        this.majors = new ArrayList<Major>();
    }

    public String getName() {
        return name;
    }

    public void addMajor(Major major) {
        majors.add(major);
    }

    public ArrayList<Major> getMajors() {
        return majors;
    }

    @Override
    public String toString() {
        return name;
    }
}