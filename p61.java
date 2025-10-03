import java.io.*;
import java.util.*;

class Student {
    private String name;
    private List<Integer> marks;
    private double average;
    private char grade;

    public Student(String name, List<Integer> marks) {
        this.name = name;
        this.marks = marks;
        calculateAverage();
        assignGrade();
    }

    private void calculateAverage() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        this.average = (double) sum / marks.size();
    }

    private void assignGrade() {
        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 50) grade = 'D';
        else grade = 'F';
    }

    public void printReport() {
        System.out.println(" Student Name : " + name);
        System.out.println(" Marks        : " + marks);
        System.out.printf(" Average      : %.2f%n", average);
        System.out.println(" Grade        : " + grade);
    }
}

public class p61 {
    public static void main(String[] args) {
        String fileName = "students.txt";  // input file
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\s+");

                String name = parts[0];
                List<Integer> marks = new ArrayList<>();

                for (int i = 1; i < parts.length; i++) {
                    marks.add(Integer.parseInt(parts[i]));
                }

                students.add(new Student(name, marks));
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        for (Student s : students) {
            s.printReport();
        }
        System.out.println("24DCS139 Ayush Thummar");
    }
}
