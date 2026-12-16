/** Represents one student and their academic progress. */
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }

    public void setName(String name) { this.name = requireText(name, "name"); }
    public void setId(String id) { this.id = requireText(id, "id"); }
    public void setMajor(String major) { this.major = requireText(major, "major"); }

    /** Sets GPA on the common 0.0–4.0 scale. */
    public void setGpa(double gpa) {
        if (Double.isNaN(gpa) || Double.isInfinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Credits to add cannot be negative.");
        }
        this.credits += c;
    }

    public void updateGPA(double newGPA) { setGpa(newGPA); }

    public boolean isHonors() { return gpa >= 3.5; }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US,
                "Student{name='%s', id='%s', major='%s', GPA=%.2f, credits=%d}",
                name, id, major, gpa, credits);
    }
}
