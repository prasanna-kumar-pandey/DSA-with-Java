/*
 * Problem   : Maximum XOR of two numbers in an array
 * Sheets    : Striver A2Z #444 (Step 17.2: Problems)
 * Practice  : https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/
 *
 * QUESTION
 * Return the maximum of nums[i] XOR nums[j] over all pairs.
 *
 * APPROACH
 * Insert every number into a binary trie (bits 31 → 0). For each number walk the trie preferring the opposite bit; every time the opposite bit exists, that bit of the answer is 1.
 *
 * COMPLEXITY: Time O(32 · n), Space O(32 · n)
 *
 * Run: java Q010_MaximumXorTwoNumbers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_MaximumXorTwoNumbers {
    static class Node { Node[] ch = new Node[2]; }

    static void insert(Node root, int x) {
        Node cur = root;
        for (int i = 31; i >= 0; i--) {
            int b = (x >> i) & 1;
            if (cur.ch[b] == null) cur.ch[b] = new Node();
            cur = cur.ch[b];
        }
    }

    static int bestXor(Node root, int x) {
        Node cur = root;
        int res = 0;
        for (int i = 31; i >= 0; i--) {
            int b = (x >> i) & 1;
            if (cur.ch[1 - b] != null) { res |= 1 << i; cur = cur.ch[1 - b]; } else cur = cur.ch[b];
        }
        return res;
    }

    static int findMaximumXOR(int[] a) {
        Node root = new Node();
        for (int x : a) insert(root, x);
        int best = 0;
        for (int x : a) best = Math.max(best, bestXor(root, x));
        return best;
    }

    public static void main(String[] args) {
        check(findMaximumXOR(new int[]{3, 10, 5, 25, 2, 8}), 28);
        check(findMaximumXOR(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}), 127);
        Random r = new Random(9);
        for (int t = 0; t < 100; t++) {
            int[] a = r.ints(1 + r.nextInt(20), 0, 1000).toArray();
            int brute = 0;
            for (int x : a) for (int y : a) brute = Math.max(brute, x ^ y);
            if (findMaximumXOR(a) != brute) throw new AssertionError();
        }
        System.out.println("  100 random arrays match the O(n^2) brute force   [OK]");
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
