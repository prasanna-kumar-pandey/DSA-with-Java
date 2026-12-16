/*
 * Problem   : Check whether BST contains Dead end
 * Sheets    : Love Babbar 450 #216 (Binary Search Trees)
 *
 * QUESTION
 * A BST holds positive integers. A dead end is a leaf after which no new value can be inserted. Does the BST contain a dead end?
 *
 * APPROACH
 * Pass the open range (min, max) of allowed values down the tree (start [1, ∞)). A leaf is a dead end when its allowed range contains only its own value: min == max.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q018_BstDeadEnd.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_BstDeadEnd {
    static boolean dead(TreeNode n, int min, int max) {
        if (n == null) return false;
        if (n.left == null && n.right == null) return min == max;
        return dead(n.left, min, n.val - 1) || dead(n.right, n.val + 1, max);
    }

    static boolean isDeadEnd(TreeNode root) { return dead(root, 1, Integer.MAX_VALUE); }

    public static void main(String[] args) {
        check(isDeadEnd(tree(8, 5, 9, 2, 7, null, null, 1)), true);
        check(isDeadEnd(tree(8, 7, 10, 2, null, 9, 13)), true);
        check(isDeadEnd(tree(8, 5, 11, 2, 7)), false);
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
