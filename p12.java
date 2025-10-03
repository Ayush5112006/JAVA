import java.util.*;

class Student {
    private int id;
    private String name;
    private List<Course> courses;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    class Course {
        String courseName;
        Course(String courseName) {
            this.courseName = courseName;
        }
        public String toString() {
            return courseName;
        }
    }

    public void addCourse(String courseName) {
        Course c = new Course(courseName);
        courses.add(c);
    }

    public void showCourses() {
        System.out.println(name + "'s Courses: " + courses);
    }

    public void semesterEnrollments() {
        class Semester {
            int semesterNo;
            Semester(int semesterNo) { this.semesterNo = semesterNo; }
            void display() {
                System.out.println(name + " enrolled in Semester " + semesterNo);
            }
        }
        Semester s1 = new Semester(1);
        s1.display();
    }

    public void checkScholarship() {
        Runnable scholarship = new Runnable() {
            public void run() {
                if (courses.size() > 2) {
                    System.out.println(name + " is eligible for scholarship.");
                } else {
                    System.out.println(name + " is not eligible for scholarship.");
                }
            }
        };
        scholarship.run();
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id == s.id && Objects.equals(name, s.name);
    }

    public int hashCode() {
        return Objects.hash(id, name);
    }

    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}

public class p12 {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Alice");
        Student s2 = new Student(2, "Bob");
        Student s3 = new Student(1, "Alice");

        s1.addCourse("Math");
        s1.addCourse("Science");
        s1.addCourse("English");

        s2.addCourse("History");

        s1.showCourses();
        s2.showCourses();

        s1.semesterEnrollments();
        s2.semesterEnrollments();

        s1.checkScholarship();
        s2.checkScholarship();

        System.out.println(s1.equals(s3));
        System.out.println(s1.hashCode());
        System.out.println(s1.toString());

        System.out.println("24DCS139 Ayush Thummar");
    }
}
