import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for Student Record Management System.
 * This program demonstrates CRUD operations using ArrayList and Scanner.
 */
public class StudentRecordManagement {

    // ArrayList to store Student objects
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Record Management System ===");
        
        boolean exit = false;
        while (!exit) {
            // Displaying the Menu
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    /**
     * Method to Add a new Student to the ArrayList.
     */
    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = scanner.nextDouble();

        // Create a new Student object and add to list
        Student newStudent = new Student(id, name, marks);
        studentList.add(newStudent);

        System.out.println("Student added successfully!");
    }

    /**
     * Method to View all students currently in the list.
     */
    private static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    /**
     * Method to Update an existing student's name or marks by ID.
     */
    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        boolean found = false;
        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.print("Enter new Name (current: " + s.getName() + "): ");
                String newName = scanner.nextLine();
                System.out.print("Enter new Marks (current: " + s.getMarks() + "): ");
                double newMarks = scanner.nextDouble();

                s.setName(newName);
                s.setMarks(newMarks);
                
                System.out.println("Student record updated successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    /**
     * Method to Delete a student from the list by ID.
     */
    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = scanner.nextInt();

        boolean removed = studentList.removeIf(s -> s.getId() == id);

        if (removed) {
            System.out.println("Student record deleted successfully!");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
}
