/** Demonstrates the student management classes and array-processing methods. */
public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina Sadykova", "S001", "Computer Science"),
            new Student("Timur Karimov", "S002", "Mathematics"),
            new Student("Dana Omarova", "S003", "Physics"),
            new Student("Arman Bekov", "S004", "Computer Science"),
            new Student("Sara Nurgali", "S005", "Biology")
        };

        double[] gpas = {3.85, 3.40, 3.72, 3.10, 3.95};
        int[] earnedCredits = {54, 72, 48, 90, 36};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(earnedCredits[i]);
        }

        System.out.println("=== Student Management System ===");
        System.out.println("Students:");
        for (Student student : students) {
            System.out.println("  " + student);
        }

        Course course = new Course("Object-Oriented Programming", "Dr. A. Teacher", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCourse:");
        System.out.println("  " + course);
        System.out.println("  Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf(java.util.Locale.US, "  Average course GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\nArray calculations:");
        System.out.println("  Highest GPA student: " + getTopStudent(students).getName());
        System.out.println("  Honors students (GPA >= 3.5): " + countHonors(students));
        System.out.println("  Total credits earned: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        validateArray(arr);
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        validateArray(arr);
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) count++;
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        validateArray(arr);
        int total = 0;
        for (Student student : arr) {
            if (student != null) total += student.getCredits();
        }
        return total;
    }

    private static void validateArray(Student[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Student array cannot be null.");
        }
    }
}
