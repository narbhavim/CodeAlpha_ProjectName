import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add a new student
    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter student marks (0-100): ");

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid marks!");
            sc.nextLine();
            return;
        }

        double marks = sc.nextDouble();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        students.add(new Student(name, marks));

        System.out.println("Student added successfully!");
    }

    // Display all students
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n----- STUDENT DETAILS -----");

        System.out.printf("%-20s %-10s%n", "Name", "Marks");

        for (Student s : students) {
            System.out.printf("%-20s %-10.2f%n",
                    s.name, s.marks);
        }
    }

    // Calculate average marks
    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double average = total / students.size();

        System.out.printf("Average Marks: %.2f%n", average);
    }

    // Find highest and lowest marks
    static void findHighestAndLowest() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.marks > highest.marks) {
                highest = s;
            }

            if (s.marks < lowest.marks) {
                lowest = s;
            }
        }

        System.out.println("Highest Scorer: " + highest.name
                + " - " + highest.marks);

        System.out.println("Lowest Scorer: " + lowest.name
                + " - " + lowest.marks);
    }

    // Main summary report
    static void summaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== SUMMARY REPORT =====");

        displayStudents();
        calculateAverage();
        findHighestAndLowest();

        System.out.println("==========================");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest and Lowest");
            System.out.println("5. Summary Report");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    findHighestAndLowest();
                    break;

                case 5:
                    summaryReport();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}