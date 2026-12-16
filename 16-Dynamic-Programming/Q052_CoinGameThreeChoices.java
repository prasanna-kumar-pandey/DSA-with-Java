/*
 * Problem   : Coin game winner where every player has three choices
 * Sheets    : Love Babbar 450 #424 (Dynamic Programming)
 *
 * QUESTION
 * There are n coins. Players A and B alternately remove 1, x or y coins; whoever takes the last coin wins. A starts. Who wins with perfect play?
 *
 * APPROACH
 * win[i] = can the player to move win with i coins left = some move leads to a losing position for the opponent: !win[i−1] || !win[i−x] || !win[i−y]. win[0] = false.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q052_CoinGameThreeChoices.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q052_CoinGameThreeChoices {
    static String findWinner(int n, int x, int y) {
        boolean[] win = new boolean[n + 1];
        for (int i = 1; i <= n; i++)
            win[i] = !win[i - 1] || (i >= x && !win[i - x]) || (i >= y && !win[i - y]);
        return win[n] ? "A" : "B";
    }

    public static void main(String[] args) {
        check(findWinner(5, 3, 4), "A");
        check(findWinner(2, 3, 4), "B");
        check(findWinner(1, 3, 4), "A");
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
