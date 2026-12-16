/*
 * Problem   : N Queen
 * Sheets    : Striver A2Z #173 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #255 (BackTracking)
 * Practice  : https://leetcode.com/problems/n-queens/
 *
 * QUESTION
 * Place n queens on an n×n board so that no two attack each other. Return all solutions (each as a list of row strings).
 *
 * APPROACH
 * Place one queen per column (or row). Keep three boolean arrays for used rows, used "/" diagonals (r + c) and used "\" diagonals (r - c + n - 1) so each safety check is O(1).
 *
 * COMPLEXITY: Time O(n!), Space O(n²) for the board
 *
 * Run: java Q030_NQueens.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_NQueens {
    static void solve(int row, int n, char[][] board, boolean[] cols, boolean[] d1, boolean[] d2, List<List<String>> out) {
        if (row == n) {
            List<String> sol = new ArrayList<>();
            for (char[] r : board) sol.add(new String(r));
            out.add(sol);
            return;
        }
        for (int c = 0; c < n; c++) {
            if (cols[c] || d1[row + c] || d2[row - c + n - 1]) continue;
            board[row][c] = 'Q';
            cols[c] = d1[row + c] = d2[row - c + n - 1] = true;
            solve(row + 1, n, board, cols, d1, d2, out);
            board[row][c] = '.';
            cols[c] = d1[row + c] = d2[row - c + n - 1] = false;
        }
    }

    static List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (char[] r : board) Arrays.fill(r, '.');
        List<List<String>> out = new ArrayList<>();
        solve(0, n, board, new boolean[n], new boolean[2 * n], new boolean[2 * n], out);
        return out;
    }

    public static void main(String[] args) {
        check(solveNQueens(4), List.of(List.of(".Q..", "...Q", "Q...", "..Q."), List.of("..Q.", "Q...", "...Q", ".Q..")));
        check(solveNQueens(1), List.of(List.of("Q")));
        check(solveNQueens(8).size(), 92);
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
