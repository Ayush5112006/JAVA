import java.util.Scanner;

public class p44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] signals = line.split(" ");

        int sum = 0;
        int corruptCount = 0;

        for (String signal : signals) {
            try {
                int value = Integer.parseInt(signal);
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

        sc.close();
    }
}
