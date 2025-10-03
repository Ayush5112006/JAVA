import java.util.Scanner;

public class p331 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            String input1 = sc.nextLine();
            double num1 = Double.parseDouble(input1);

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            System.out.print("Enter second number: ");
            String input2 = sc.next();
            double num2 = Double.parseDouble(input2);

            double result = 0;

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        throw new ArithmeticException("Division by zero not allowed!");
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Invalid operator! Use +, -, *, or /.");
                    return;
            }

            System.out.println("Result: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Calculation finished.");
            sc.close();
        }
        System.out.println("24DCS139 Ayush Thummar");
    }
}
