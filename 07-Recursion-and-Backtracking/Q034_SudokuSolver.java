/*
 * Problem   : Sudoko Solver
 * Sheets    : Striver A2Z #177 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #258 (BackTracking)
 * Practice  : https://leetcode.com/problems/sudoku-solver/
 *
 * QUESTION
 * Fill a 9×9 Sudoku so that each row, column and 3×3 box contains 1–9 exactly once ('.' marks empty cells).
 *
 * APPROACH
 * Find the next empty cell, try digits 1–9 that are valid in its row, column and box, recurse, and undo on failure. Boolean tables rows[r][d], cols[c][d], boxes[b][d] make each check O(1).
 *
 * COMPLEXITY: Time O(9^(empty cells)) worst, much faster in practice; Space O(81)
 *
 * Run: java Q034_SudokuSolver.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_SudokuSolver {
    static boolean[][] rows = new boolean[9][10], cols = new boolean[9][10], boxes = new boolean[9][10];

    static boolean solve(char[][] b, int pos) {
        if (pos == 81) return true;
        int r = pos / 9, c = pos % 9;
        if (b[r][c] != '.') return solve(b, pos + 1);
        int box = (r / 3) * 3 + c / 3;
        for (int d = 1; d <= 9; d++) {
            if (rows[r][d] || cols[c][d] || boxes[box][d]) continue;
            b[r][c] = (char) ('0' + d);
            rows[r][d] = cols[c][d] = boxes[box][d] = true;
            if (solve(b, pos + 1)) return true;
            rows[r][d] = cols[c][d] = boxes[box][d] = false;
            b[r][c] = '.';
        }
        return false;
    }

    static void solveSudoku(char[][] b) {
        rows = new boolean[9][10]; cols = new boolean[9][10]; boxes = new boolean[9][10];
        for (int r = 0; r < 9; r++) for (int c = 0; c < 9; c++) if (b[r][c] != '.') {
            int d = b[r][c] - '0';
            rows[r][d] = cols[c][d] = boxes[(r / 3) * 3 + c / 3][d] = true;
        }
        solve(b, 0);
    }

    public static void main(String[] args) {
        String[] puzzle = {"53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79"};
        char[][] b = new char[9][];
        for (int i = 0; i < 9; i++) b[i] = puzzle[i].toCharArray();
        solveSudoku(b);
        String[] expected = {"534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"};
        for (int i = 0; i < 9; i++) check(new String(b[i]), expected[i]);
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
