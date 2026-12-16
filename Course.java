/** A course that keeps a fixed-size array of enrolled students. */
public class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        this.courseName = requireText(courseName, "courseName");
        this.instructor = requireText(instructor, "instructor");
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Array size must be greater than zero.");
        }
        this.students = new Student[arraySize];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public Student[] getStudents() { return students.clone(); }

    public void setCourseName(String courseName) {
        this.courseName = requireText(courseName, "courseName");
    }

    public void setInstructor(String instructor) {
        this.instructor = requireText(instructor, "instructor");
    }

    /** Inserts a student at the requested zero-based position. */
    public void addStudent(Student student, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Student index is outside the course array.");
        }
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students[index] = student;
    }

    /** Returns 0.0 when there are no students in the course. */
    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    /** Returns null when the course has no enrolled students. */
    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null && (highest == null
                    || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) {
            if (student != null) count++;
        }
        return String.format(java.util.Locale.US,
                "Course{name='%s', instructor='%s', enrolled=%d/%d, average GPA=%.2f}",
                courseName, instructor, count, students.length, courseAverageGPA());
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }
}
