/*
 * Problem   : Minimize Cash Flow among a given set of friends who have borrowed money from each other
 * Sheets    : Love Babbar 450 #229 (Greedy) · Love Babbar 450 #371 (Graph)
 *
 * QUESTION
 * graph[i][j] is the money person i owes person j. Settle all debts with the minimum number of transactions (greedy version).
 *
 * APPROACH
 * Compute every person's net amount (received − paid). Repeatedly let the biggest debtor pay the biggest creditor min(|debt|, credit); at least one of them is settled each time, so there are at most n − 1 transactions.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q012_MinimizeCashFlow.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_MinimizeCashFlow {
    static List<int[]> minCashFlow(int[][] g) {
        int n = g.length;
        int[] net = new int[n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { net[j] += g[i][j]; net[i] -= g[i][j]; }
        List<int[]> tx = new ArrayList<>();
        while (true) {
            int cr = 0, db = 0;
            for (int i = 1; i < n; i++) { if (net[i] > net[cr]) cr = i; if (net[i] < net[db]) db = i; }
            if (net[cr] == 0 && net[db] == 0) break;
            int amt = Math.min(net[cr], -net[db]);
            tx.add(new int[]{db, cr, amt});
            net[cr] -= amt;
            net[db] += amt;
        }
        return tx;
    }

    public static void main(String[] args) {
        int[][] g = {{0, 1000, 2000}, {0, 0, 5000}, {0, 0, 0}};
        List<int[]> tx = minCashFlow(g);
        check(tx.size(), 2);
        check(tx.get(0), new int[]{1, 2, 4000});
        check(tx.get(1), new int[]{0, 2, 3000});
        tx.forEach(t -> System.out.println("  person " + t[0] + " pays " + t[2] + " to person " + t[1]));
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
