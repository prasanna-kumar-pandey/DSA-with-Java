/*
 * Problem   : Maximum XOR With an Element From Array
 * Sheets    : Striver A2Z #445 (Step 17.2: Problems)
 * Practice  : https://leetcode.com/problems/maximum-xor-with-an-element-from-array/
 *
 * QUESTION
 * For each query (x, m) return the maximum x XOR a over array elements a ≤ m, or -1 if no element is ≤ m.
 *
 * APPROACH
 * Offline: sort the array and the queries by m. For each query insert all array elements ≤ m into the binary trie, then answer with the greedy opposite-bit walk.
 *
 * COMPLEXITY: Time O((n + q) · 32 + sorting), Space O(32 · n)
 *
 * Run: java Q011_MaximumXorWithElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_MaximumXorWithElement {
    static class Node { Node[] ch = new Node[2]; }

    static int[] maximizeXor(int[] nums, int[][] queries) {
        int[] a = nums.clone();
        Arrays.sort(a);
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparingInt(i -> queries[i][1]));
        Node root = new Node();
        int[] ans = new int[queries.length];
        int idx = 0;
        for (int qi : order) {
            int x = queries[qi][0], m = queries[qi][1];
            while (idx < a.length && a[idx] <= m) {
                Node cur = root;
                for (int i = 31; i >= 0; i--) { int b = (a[idx] >> i) & 1; if (cur.ch[b] == null) cur.ch[b] = new Node(); cur = cur.ch[b]; }
                idx++;
            }
            if (idx == 0) { ans[qi] = -1; continue; }
            Node cur = root;
            int res = 0;
            for (int i = 31; i >= 0; i--) {
                int b = (x >> i) & 1;
                if (cur.ch[1 - b] != null) { res |= 1 << i; cur = cur.ch[1 - b]; } else cur = cur.ch[b];
            }
            ans[qi] = res;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(maximizeXor(new int[]{0, 1, 2, 3, 4}, new int[][]{{3, 1}, {1, 3}, {5, 6}}), new int[]{3, 3, 7});
        check(maximizeXor(new int[]{5, 2, 4, 6, 6, 3}, new int[][]{{12, 4}, {8, 1}, {6, 3}}), new int[]{15, -1, 5});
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
