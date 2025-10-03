import java.util.concurrent.*;
import java.util.*;

class Coder implements Runnable {
    private String name;
    private Leaderboard leaderboard;
    private int[] scores;

    public Coder(String name, Leaderboard leaderboard, int[] scores) {
        this.name = name;
        this.leaderboard = leaderboard;
        this.scores = scores;
    }

    @Override
    public void run() {
        for (int score : scores) {
            leaderboard.submitScore(name, score);
            try {
                Thread.sleep(50); 
            } catch (InterruptedException e) {
                System.out.println(name + " interrupted");
            }
        }
    }
}

class Leaderboard {
    private ConcurrentSkipListMap<Integer, List<String>> leaderboard = new ConcurrentSkipListMap<>(Collections.reverseOrder());
    private final int MAX_ENTRIES = 10;
    private int totalPrintedLines = 0;

    public synchronized void submitScore(String coderName, int score) {
        leaderboard.compute(score, (k, v) -> {
            if (v == null) v = new ArrayList<>();
            v.add(coderName);
            return v;
        });

        trimLeaderboard();
        displayLeaderboard();
        System.out.println("24DCS139 Ayush Thummar");

        totalPrintedLines++;
        if (totalPrintedLines >= 10) {
            System.exit(0); 
        }
    }

    private void trimLeaderboard() {
        while (getTotalEntries() > MAX_ENTRIES) {
            Integer lowestScore = leaderboard.lastKey();
            List<String> coders = leaderboard.get(lowestScore);
            coders.remove(coders.size() - 1);
            if (coders.isEmpty()) leaderboard.remove(lowestScore);
        }
    }

    private int getTotalEntries() {
        return leaderboard.values().stream().mapToInt(List::size).sum();
    }

    public void displayLeaderboard() {
        int rank = 1;
        for (Map.Entry<Integer, List<String>> entry : leaderboard.entrySet()) {
            int score = entry.getKey();
            for (String coder : entry.getValue()) {
                System.out.println(rank + ". " + coder + " - " + score);
                rank++;
                if (rank > MAX_ENTRIES) break;
            }
            if (rank > MAX_ENTRIES) break;
        }
    }
}

public class p54 {
    public static void main(String[] args) {
        Leaderboard leaderboard = new Leaderboard();

        int[] aliceScores = {500, 700, 650};
        int[] bobScores = {600, 550, 720};
        int[] charlieScores = {800, 750, 820};

        Thread t1 = new Thread(new Coder("Alice", leaderboard, aliceScores));
        Thread t2 = new Thread(new Coder("Bob", leaderboard, bobScores));
        Thread t3 = new Thread(new Coder("Charlie", leaderboard, charlieScores));

        t1.start();
        t2.start();
        t3.start();
    }
}
