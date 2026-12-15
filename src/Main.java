
public class Main {

    // Find student with highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }

        return top;
    }

    // Count honors students
    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    // Calculate total credits
    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        // Create students
        Student[] students = new Student[5];

        students[0] = new Student("Aman", "001", "IT");
        students[1] = new Student("Alex", "002", "Computer Science");
        students[2] = new Student("John", "003", "Software Engineering");
        students[3] = new Student("Sara", "004", "Data Science");
        students[4] = new Student("David", "005", "Cybersecurity");

        // Update GPA and credits
        students[0].updateGPA(3.8);
        students[0].addCredits(30);

        students[1].updateGPA(3.2);
        students[1].addCredits(25);

        students[2].updateGPA(3.6);
        students[2].addCredits(40);

        students[3].updateGPA(3.9);
        students[3].addCredits(35);

        students[4].updateGPA(2.8);
        students[4].addCredits(20);

        // Print all students
        System.out.println("=== STUDENT INFORMATION ===");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        // Create course
        Course course = new Course(
                "Object-Oriented Programming",
                "Mr. Smith",
                5
        );

        // Add students to course
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        // Course information
        System.out.println("\n=== COURSE INFORMATION ===");
        System.out.println(course);

        System.out.println("Highest credit student: "
                + course.highestCreditStudent().getName());

        // Array processing
        System.out.println("\n=== ARRAY PROCESSING ===");

        System.out.println("Top student: "
                + getTopStudent(students).getName());

        System.out.println("Honors students: "
                + countHonors(students));

        System.out.println("Total credits: "
                + totalCredits(students));
    }
}
