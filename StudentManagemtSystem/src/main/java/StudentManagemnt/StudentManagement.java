package StudentManagemnt;
import java.util.*;

public class StudentManagement {
    private ArrayList<Student> students;

    public StudentManagement() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public boolean editStudent(String id, String newName, int newAge) {
        Student s = findStudentById(id);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            System.out.println("Student updated successfully!");
            return true;
        }
        System.out.println("Student not found.");
        return false;
    }

    public boolean removeStudent(String id) {
        Student s = findStudentById(id);
        if (s != null) {
            students.remove(s);
            System.out.println("Student removed successfully!");
            return true;
        }
        System.out.println("Student not found.");
        return false;
    }

    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public void displayStudentAverage(String id) {
        Student s = findStudentById(id);
        if (s != null) {
            System.out.println("Average grade for " + s.getName() + " is: " + s.calculateAverage());
        } else {
            System.out.println("Student not found.");
        }
    }


}
