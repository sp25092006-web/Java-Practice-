import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static String[] names = new String[100];
    static int[] rollNumbers = new int[100];
    static int[] ages = new int[100];
    static double[] marks = new double[100];

    static int studentCount = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    // Add Student
    static void addStudent() {

        if (studentCount >= 100) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.println("\n--- Add Student ---");

        System.out.print("Enter Roll Number: ");
        rollNumbers[studentCount] = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        names[studentCount] = sc.nextLine();

        System.out.print("Enter Age: ");
        ages[studentCount] = sc.nextInt();

        System.out.print("Enter Marks: ");
        marks[studentCount] = sc.nextDouble();

        if (marks[studentCount] < 0 || marks[studentCount] > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        studentCount++;

        System.out.println("Student added successfully!");
    }

    // View Students
    static void viewStudents() {

        if (studentCount == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n--- Student List ---");

        for (int i = 0; i < studentCount; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Roll Number : " + rollNumbers[i]);
            System.out.println("Name        : " + names[i]);
            System.out.println("Age         : " + ages[i]);
            System.out.println("Marks       : " + marks[i]);
            System.out.println("Grade       : " + calculateGrade(marks[i]));
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {

                System.out.println("\nStudent Found!");
                System.out.println("Roll Number : " + rollNumbers[i]);
                System.out.println("Name        : " + names[i]);
                System.out.println("Age         : " + ages[i]);
                System.out.println("Marks       : " + marks[i]);
                System.out.println("Grade       : " + calculateGrade(marks[i]));

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        int index = -1;

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == roll) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Student not found!");
            return;
        }

        // Shift students left
        for (int i = index; i < studentCount - 1; i++) {

            rollNumbers[i] = rollNumbers[i + 1];
            names[i] = names[i + 1];
            ages[i] = ages[i + 1];
            marks[i] = marks[i + 1];
        }

        studentCount--;

        System.out.println("Student deleted successfully!");
    }

    // Calculate Grade
    static char calculateGrade(double marks) {

        if (marks >= 90) {
            return 'A';
        } 
        else if (marks >= 75) {
            return 'B';
        } 
        else if (marks >= 60) {
            return 'C';
        } 
        else if (marks >= 40) {
            return 'D';
        } 
        else {
            return 'F';
        }
    }
}