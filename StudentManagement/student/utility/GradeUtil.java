package student.utility;

public class GradeUtil {
    // Calculate grade based on marks
    public static String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    // Validate marks range
    public static boolean validateMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
}
