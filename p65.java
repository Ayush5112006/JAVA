import java.io.*;
import java.util.*;

public class p65 {

    private static final String DEFAULT_FILENAME = "sudoku.txt";

    public static void main(String[] args) {
        String filename = (args.length > 0) ? args[0] : DEFAULT_FILENAME;

        try {
            int[][] grid = readSudokuFromFile(filename);
            if (grid == null) {
                System.out.println("Failed to read a complete 9x9 Sudoku from file: " + filename);
                System.out.println("24DCS139 Ayush Thummar");
                return;
            }

            boolean valid = isValidSudoku(grid);

            if (valid) {
                System.out.println("The Sudoku solution is VALID.");
            } else {
                System.out.println("The Sudoku solution is INVALID.");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format encountered: " + e.getMessage());
        } finally {
            System.out.println("24DCS139 Ayush Thummar");
        }
    }
    private static int[][] readSudokuFromFile(String filename) throws IOException {
        List<Integer> numbers = new ArrayList<>(81);

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null && numbers.size() < 81) {
                String sanitized = line.replaceAll("[^0-9\\s]", " ");
                String[] tokens = sanitized.trim().split("\\s+");
                for (String tok : tokens) {
                    if (tok.isEmpty()) continue;
                    int val;
                    try {
                        val = Integer.parseInt(tok);
                    } catch (NumberFormatException ex) {
                        continue;
                    }
                    if (val >= 1 && val <= 9) {
                        numbers.add(val);
                        if (numbers.size() == 81) break;
                    } else {
                        numbers.add(val);
                        if (numbers.size() == 81) break;
                    }
                }
            }
        }

        if (numbers.size() < 81) {
            return null;
        }

        int[][] grid = new int[9][9];
        for (int i = 0; i < 81; i++) {
            grid[i / 9][i % 9] = numbers.get(i);
        }
        return grid;
    }
    private static boolean isValidSudoku(int[][] grid) {
        if (grid.length != 9) return false;
        for (int i = 0; i < 9; i++) if (grid[i].length != 9) return false;
        for (int r = 0; r < 9; r++) {
            boolean[] seen = new boolean[10]; 
            for (int c = 0; c < 9; c++) {
                int val = grid[r][c];
                if (val < 1 || val > 9) return false;
                if (seen[val]) return false; 
                seen[val] = true;
            }
        }
        for (int c = 0; c < 9; c++) {
            boolean[] seen = new boolean[10];
            for (int r = 0; r < 9; r++) {
                int val = grid[r][c];
                if (val < 1 || val > 9) return false;
                if (seen[val]) return false;
                seen[val] = true;
            }
        }
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                boolean[] seen = new boolean[10];
                for (int r = boxRow * 3; r < boxRow * 3 + 3; r++) {
                    for (int c = boxCol * 3; c < boxCol * 3 + 3; c++) {
                        int val = grid[r][c];
                        if (val < 1 || val > 9) return false;
                        if (seen[val]) return false;
                        seen[val] = true;
                    }
                }
            }
        }

        return true;
    }
}
