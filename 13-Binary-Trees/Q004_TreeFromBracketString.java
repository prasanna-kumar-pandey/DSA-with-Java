/*
 * Problem   : Construct Binary Tree from String with Bracket Representation
 * Sheets    : Love Babbar 450 #178 (Binary Trees)
 *
 * QUESTION
 * Construct a binary tree from a string such as "4(2(3)(1))(6(5))": a number followed by up to two parenthesised subtrees (left, then right).
 *
 * APPROACH
 * Recursive descent with a shared index: read the (possibly negative) number; if '(' follows, parse the left subtree and skip ')'; same for the right subtree.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q004_TreeFromBracketString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_TreeFromBracketString {
    static int pos;

    static TreeNode parse(String s) {
        if (pos >= s.length() || s.charAt(pos) == ')') return null;
        int sign = 1, v = 0;
        if (s.charAt(pos) == '-') { sign = -1; pos++; }
        while (pos < s.length() && Character.isDigit(s.charAt(pos))) v = v * 10 + (s.charAt(pos++) - '0');
        TreeNode node = new TreeNode(sign * v);
        if (pos < s.length() && s.charAt(pos) == '(') { pos++; node.left = parse(s); pos++; }
        if (pos < s.length() && s.charAt(pos) == '(') { pos++; node.right = parse(s); pos++; }
        return node;
    }

    static TreeNode build(String s) { pos = 0; return s.isEmpty() ? null : parse(s); }

    public static void main(String[] args) {
        check(levelOrder(build("4(2(3)(1))(6(5))")), "[4, 2, 6, 3, 1, 5]");
        check(levelOrder(build("1(2)(3)")), "[1, 2, 3]");
        check(levelOrder(build("-4(2(3))(6()(7))")), "[-4, 2, 6, 3, null, null, 7]");
    }
    // ===== binary tree node + helpers: tree(1, 2, null, 3) builds a tree from level order (null = no child) =====
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }
    static TreeNode tree(Integer... a) {
        if (a.length == 0 || a[0] == null) return null;
        TreeNode root = new TreeNode(a[0]);
        Deque<TreeNode> q = new ArrayDeque<>(List.of(root));
        for (int i = 1; i < a.length; ) {
            TreeNode cur = q.poll();
            if (i < a.length && a[i] != null) { cur.left = new TreeNode(a[i]); q.offer(cur.left); }
            i++;
            if (i < a.length && a[i] != null) { cur.right = new TreeNode(a[i]); q.offer(cur.right); }
            i++;
        }
        return root;
    }
    static String levelOrder(TreeNode root) {           // inverse of tree(...): "[1, 2, null, 3]"
        List<String> out = new ArrayList<>();
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) { out.add("null"); continue; }
            out.add(String.valueOf(n.val));
            q.offer(n.left);
            q.offer(n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) out.remove(out.size() - 1);
        return out.toString();
    }
    static TreeNode find(TreeNode root, int v) {
        if (root == null || root.val == v) return root;
        TreeNode l = find(root.left, v);
        return l != null ? l : find(root.right, v);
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
