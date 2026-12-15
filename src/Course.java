
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    // Constructor
    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid array size");
        }

        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    // Add student
    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        students[index] = s;
    }

    // Calculate average GPA
    public double courseAverageGPA() {
        double total = 0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                total += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }

    // Find student with highest credits
    public Student highestCreditStudent() {
        Student highest = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null ||
                        students[i].getCredits() > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }

        return highest;
    }

    // Course information
    @Override
    public String toString() {
        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Average GPA: " + courseAverageGPA();
    }
}
