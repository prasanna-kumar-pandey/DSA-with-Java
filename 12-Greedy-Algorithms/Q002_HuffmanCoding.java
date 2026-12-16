/*
 * Problem   : Huffman Coding
 * Sheets    : Love Babbar 450 #221 (Greedy)
 *
 * QUESTION
 * Build Huffman codes for characters with given frequencies and print them in preorder of the Huffman tree.
 *
 * APPROACH
 * Min-heap of trees by frequency: repeatedly merge the two least frequent trees into a new node. The left edge is '0' and the right edge '1'; a leaf's code is its root-to-leaf path. The total encoded length Σ freq·len is the minimum possible for a prefix code.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q002_HuffmanCoding.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_HuffmanCoding {
    static class Node {
        int freq, order; char ch; Node left, right;
        Node(int f, char c, int o) { freq = f; ch = c; order = o; }
    }

    static Map<Character, String> codes;
    static List<String> preorder;

    static void walk(Node n, String code) {
        if (n.left == null) { codes.put(n.ch, code.isEmpty() ? "0" : code); preorder.add(code); return; }
        walk(n.left, code + "0");
        walk(n.right, code + "1");
    }

    static List<String> huffman(String chars, int[] f) {
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.freq != b.freq ? a.freq - b.freq : a.order - b.order);
        int order = 0;
        for (int i = 0; i < f.length; i++) pq.offer(new Node(f[i], chars.charAt(i), order++));
        while (pq.size() > 1) {
            Node a = pq.poll(), b = pq.poll(), p = new Node(a.freq + b.freq, '\0', order++);
            p.left = a; p.right = b;
            pq.offer(p);
        }
        codes = new LinkedHashMap<>();
        preorder = new ArrayList<>();
        walk(pq.poll(), "");
        return preorder;
    }

    public static void main(String[] args) {
        String chars = "abcdef";
        int[] f = {5, 9, 12, 13, 16, 45};
        List<String> pre = huffman(chars, f);
        int cost = 0;
        for (int i = 0; i < f.length; i++) cost += f[i] * codes.get(chars.charAt(i)).length();
        check(cost, 224);                                   // optimal total length
        check(pre, List.of("0", "100", "101", "1100", "1101", "111"));
        for (String a : codes.values()) for (String b : codes.values())
            if (!a.equals(b) && b.startsWith(a)) throw new AssertionError("not prefix-free");
        System.out.println("  codes: " + codes);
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
