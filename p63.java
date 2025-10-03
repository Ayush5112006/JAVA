import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Expense {
    private LocalDate date;
    private String description;
    private double amount;

    public Expense(LocalDate date, String description, double amount) {
        this.date = date;
        this.description = description;
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return date + " | " + description + " | " + amount;
    }
}

public class p63 {
    private static final String FILE_NAME = "expenses.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Daily Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Generate Monthly Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> generateMonthlySummary();
                case 4 -> {
                    System.out.println("24DCS139 Ayush Thummar");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addExpense() {
        try {
            System.out.print("Enter description: ");
            String desc = scanner.nextLine();
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            LocalDate today = LocalDate.now();
            Expense expense = new Expense(today, desc, amount);

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
                bw.write(expense.toString());
                bw.newLine();
            }

            System.out.println("Expense added successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving expense: " + e.getMessage());
        }
    }

    private static void viewExpenses() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Expense Records ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No expenses recorded yet.");
        }
    }

    private static void generateMonthlySummary() {
        Map<String, List<Double>> monthlyExpenses = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 3) continue;

                LocalDate date = LocalDate.parse(parts[0].trim());
                double amount = Double.parseDouble(parts[2].trim());

                String monthKey = date.format(formatter);
                monthlyExpenses.putIfAbsent(monthKey, new ArrayList<>());
                monthlyExpenses.get(monthKey).add(amount);
            }
        } catch (IOException e) {
            System.out.println("Error reading expenses: " + e.getMessage());
            return;
        }

        System.out.println("\n--- Monthly Summary ---");
        for (String month : monthlyExpenses.keySet()) {
            List<Double> amounts = monthlyExpenses.get(month);
            double total = amounts.stream().mapToDouble(Double::doubleValue).sum();
            double average = total / amounts.size();
            System.out.printf("%s -> Total: %.2f | Average Daily: %.2f%n", month, total, average);
        }
        
    }
}
