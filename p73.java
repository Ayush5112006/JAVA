import java.util.*;

public class p73{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> hashSet = new HashSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        int choice;
        do {
            System.out.println("\n=== Student ID Manager ===");
            System.out.println("1. Add Student ID");
            System.out.println("2. Display all IDs (HashSet - Unique)");
            System.out.println("3. Display all IDs (LinkedHashSet - Insertion Order)");
            System.out.println("4. Display all IDs (TreeSet - Sorted Order)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID (integer): ");
                    int id = sc.nextInt();
                    if (hashSet.add(id)) {
                        linkedHashSet.add(id);
                        treeSet.add(id);
                        System.out.println("Student ID added successfully!");
                    } else {
                        System.out.println("Duplicate ID! Not added.");
                    }
                    break;

                case 2:
                    System.out.println("\nStudent IDs (HashSet - Unique, Unordered): " + hashSet);
                    break;

                case 3:
                    System.out.println("\nStudent IDs (LinkedHashSet - Insertion Order): " + linkedHashSet);
                    break;

                case 4:
                    System.out.println("\nStudent IDs (TreeSet - Sorted Order): " + treeSet);
                    break;

                case 5:
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        System.out.println("\nProgram by: 24DCS139 Ayush Thummar");
        sc.close();
    }
}
