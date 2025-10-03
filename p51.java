import java.util.*;
public class p51{

    static class NumberThread extends Thread {
        @Override
        public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Number: " + i);
                    Thread.sleep(1000); 
                }
            } catch (InterruptedException e) {
                System.out.println("NumberThread interrupted: " + e.getMessage());
            }
        }
    }
    static class LetterRunnable implements Runnable {
        @Override
        public void run() {
            try {
                for (char c = 'A'; c <= 'E'; c++) {
                    System.out.println("Letter: " + c);
                    Thread.sleep(1000); 
                }
            } catch (InterruptedException e) {
                System.out.println("LetterRunnable interrupted: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();
        Thread t2 = new Thread(new LetterRunnable());

        t1.start();
        t2.start();   
        System.out.println("24DCS139 Ayush Thummar");
    }
}
