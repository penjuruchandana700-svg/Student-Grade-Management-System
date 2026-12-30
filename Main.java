
// Student class
class Student {

    String name;
    int rollNumber;
    int[] marks = new int[5];

    // Constructor
    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate percentage
    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    // Calculate grade
    char calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return 'A';
        else if (percentage >= 75)
            return 'B';
        else if (percentage >= 60)
            return 'C';
        else if (percentage >= 40)
            return 'D';
        else
            return 'F';
    }

    // Display student details
    void displayStudent() {
        System.out.printf("%-15s %-12d %-10d %-12.2f %-8c%n",
                name, rollNumber, calculateTotal(),
                calculatePercentage(), calculateGrade());
    }
}

// Main class
public class Main {

    // Check duplicate roll numbers
    static boolean hasDuplicateRollNumbers(Student[] students) {

        for (int i = 0; i < students.length; i++) {
            for (int j = i + 1; j < students.length; j++) {

                if (students[i].rollNumber == students[j].rollNumber) {
                    System.out.println("Duplicate roll number found: "
                            + students[i].rollNumber);
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        // Predefined student details
        Student[] students = {
            new Student("Rahul", 101,
                new int[]{90, 85, 95, 80, 90}),

            new Student("Priya", 102,
                new int[]{75, 80, 85, 90, 80}),

            new Student("Arjun", 103,
                new int[]{65, 70, 75, 60, 80})
        };

        // Reject duplicate roll numbers
        if (hasDuplicateRollNumbers(students)) {
            System.out.println("Please correct duplicate roll numbers.");
            return;
        }

        int n = students.length;

        // Display student report
        System.out.println("========== STUDENT REPORT ==========");

        System.out.printf("%-15s %-12s %-10s %-12s %-8s%n",
                "Name", "Roll Number", "Total",
                "Percentage", "Grade");

        System.out.println(
                "------------------------------------------------------------");

        for (Student s : students) {
            s.displayStudent();
        }

        // Find class topper
        Student topper = students[0];

        for (int i = 1; i < n; i++) {
            if (students[i].calculateTotal() >
                    topper.calculateTotal()) {
                topper = students[i];
            }
        }

        // Display class topper
        System.out.println("\n========== CLASS TOPPER ==========");
        System.out.println("Name        : " + topper.name);
        System.out.println("Roll Number : " + topper.rollNumber);
        System.out.println("Total Marks : " + topper.calculateTotal());
        System.out.println("Percentage  : " + topper.calculatePercentage());
        System.out.println("Grade       : " + topper.calculateGrade());

        // Search by predefined roll number
        int searchRollNumber = 102;

        System.out.println("\nSearching for Roll Number: "
                + searchRollNumber);

        boolean found = false;

        for (Student s : students) {
            if (s.rollNumber == searchRollNumber) {
                System.out.println("\nStudent Found!");

                System.out.printf("%-15s %-12s %-10s %-12s %-8s%n",
                        "Name", "Roll Number", "Total",
                        "Percentage", "Grade");

                s.displayStudent();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }
}
