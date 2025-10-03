import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

class LibraryLogger {
    private static final String LOG_FILE = "library_log.txt";
    public static void log(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            out.println(timeStamp + " - " + message);

        } catch (IOException e) {
            System.out.println("Error writing log: " + e.getMessage());
        }
    }
    public static void displayLogs() {
        try (BufferedReader br = new BufferedReader(new FileReader(LOG_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No logs found or error reading log file.");
        }
        
    }
}
public class p62{
    private static Scanner sc = new Scanner(System.in);
    public static void issueBook() {
        System.out.print("Enter Student Name: ");
        String student = sc.nextLine();
        System.out.print("Enter Book Title: ");
        String book = sc.nextLine();
        LibraryLogger.log("Book ISSUED | Student: " + student + " | Book: " + book);
        System.out.println("Book issued successfully.\n");
    }
    public static void returnBook() {
        System.out.print("Enter Student Name: ");
        String student = sc.nextLine();
        System.out.print("Enter Book Title: ");
        String book = sc.nextLine();
        LibraryLogger.log("Book RETURNED | Student: " + student + " | Book: " + book);
        System.out.println("Book returned successfully.\n");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Logs");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: issueBook(); break;
                case 2: returnBook(); break;
                case 3: LibraryLogger.displayLogs(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!\n");
            }

        } while (choice != 4);
        System.out.println("24DCS139 Ayush Thummar");
    }
}
