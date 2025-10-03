import java.io.*;
class LineCounter implements Runnable {
    private String fileName;

    public LineCounter(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        int lineCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            while (br.readLine() != null) {
                lineCount++;
            }
            System.out.println(Thread.currentThread().getName() + " - File: " + fileName + " has " + lineCount + " lines.");
        } catch (FileNotFoundException e) {
            System.out.println(Thread.currentThread().getName() + " - File not found: " + fileName);
        } catch (IOException e) {
            System.out.println(Thread.currentThread().getName() + " - Error reading file: " + fileName);
        }
    }
}

public class p53{
    public static void main(String[] args) {
        String file1 = "file1.txt";
        String file2 = "file2.txt";
        String file3 = "file3.txt";
        Thread t1 = new Thread(new LineCounter(file1), "Thread-1");
        Thread t2 = new Thread(new LineCounter(file2), "Thread-2");
        Thread t3 = new Thread(new LineCounter(file3), "Thread-3");
        t1.start();
        t2.start();
        t3.start();
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("All files processed.");
        System.out.println("24DCS139 Ayush Thummar");
    }
}
