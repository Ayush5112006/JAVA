import java.util.concurrent.*;
import java.util.*;
class CompressTask implements Callable<String> {
    private String chunk;
    private int chunkNumber;

    public CompressTask(String chunk, int chunkNumber) {
        this.chunk = chunk;
        this.chunkNumber = chunkNumber;
    }

    @Override
    public String call() throws Exception {
        long startTime = System.currentTimeMillis();
        String compressed = compress(chunk);
        long endTime = System.currentTimeMillis();
        System.out.println("Chunk " + chunkNumber + " compressed in " + (endTime - startTime) + " ms");
        return compressed;
    }

    private String compress(String input) {
        StringBuilder sb = new StringBuilder();
        char prev = '\0';
        for (char c : input.toCharArray()) {
            if (c != prev) {
                sb.append(c);
                prev = c;
            }
        }
        return sb.reverse().toString();
    }
}

public class p55 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        String[] fileChunks = {
            "aaaaabbbbcccccddddd",
            "11111222223333344444",
            "xxxxxxyyyyyzzzzz",
            "abcdefabcdefabcdef",
            "hhhhhhhhiiiiiii"
        };
        int numThreads = 3;
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        List<Future<String>> futures = new ArrayList<>();

        long overallStart = System.currentTimeMillis();
        for (int i = 0; i < fileChunks.length; i++) {
            futures.add(executor.submit(new CompressTask(fileChunks[i], i+1)));
        }
        for (Future<String> future : futures) {
            String compressedChunk = future.get(); 
        }

        long overallEnd = System.currentTimeMillis();
        System.out.println("All chunks compressed in " + (overallEnd - overallStart) + " ms");
        System.out.println("24DCS139 Ayush Thummar");

        executor.shutdown();
    }
}
