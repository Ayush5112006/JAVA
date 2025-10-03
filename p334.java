import java.util.*;

public class p334 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter signals (space-separated):");
        String input = sc.nextLine();
        String[] tokens = input.split("\\s+");

        int sum = 0;
        int corruptCount = 0;

        for (String token : tokens) {
            try {
                int value = Integer.parseInt(token);

                if (value < 1 || value > 1000) {
                    throw new IllegalArgumentException("Out of range: " + value);
                }

                sum += value;
            } catch (NumberFormatException e) {
                corruptCount++;
            } catch (IllegalArgumentException e) {
                corruptCount++;
            }
        }

        System.out.println(sum);
        System.out.println(corruptCount);

        System.out.println("24DCS139 Ayush Thummar");
    }
}
