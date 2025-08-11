package StudentManagemnt;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagement sms = new StudentManagement();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Add Grade to Student");
            System.out.println("6. Display Student Average");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    try {
                        int age = sc.nextInt();
                        sc.nextLine();
                        sms.addStudent(new Student(id, name, age));
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid age! Must be a number.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to edit: ");
                    String editId = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    try {
                        int newAge = sc.nextInt();
                        sc.nextLine();
                        sms.editStudent(editId, newName, newAge);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid age input!");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to remove: ");
                    String removeId = sc.nextLine();
                    sms.removeStudent(removeId);
                    break;

                case 4:
                    sms.displayAllStudents();
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    String gradeId = sc.nextLine();
                    Student student = sms.findStudentById(gradeId);
                    if (student != null) {
                        System.out.print("Enter Grade: ");
                        try {
                            double grade = sc.nextDouble();
                            sc.nextLine();
                            student.addGrade(grade);
                            System.out.println("Grade added successfully!");
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid grade input!");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student ID: ");
                    String avgId = sc.nextLine();
                    sms.displayStudentAverage(avgId);
                    break;

                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

}


