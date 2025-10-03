package student.services;

import java.util.ArrayList;
import java.util.List;
import student.details.Student;
import student.utility.GradeUtil;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    // Register student
    public void registerStudent(int id, String name, int marks) {
        if (!GradeUtil.validateMarks(marks)) {
            System.out.println(" Invalid marks! Must be between 0 and 100.");
            return;
        }
        Student s = new Student(id, name, marks);
        students.add(s);
        System.out.println("Student registered successfully!");
    }

    // List all students
    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : students) {
            s.displayInfo();
            System.out.println("   Grade: " + GradeUtil.calculateGrade(s.getMarks()));
        }
    }

    // Search student by ID
    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found:");
                s.displayInfo();
                System.out.println("   Grade: " + GradeUtil.calculateGrade(s.getMarks()));
                return;
            }
        }
        System.out.println(" Student with ID " + id + " not found.");
    }
}
