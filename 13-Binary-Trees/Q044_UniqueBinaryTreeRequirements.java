/*
 * Problem   : Requirements needed to construct a Unique Binary Tree | Theory
 * Sheets    : Striver A2Z #306 (Step 13.3: Hard Problems)
 *
 * QUESTION
 * Which pairs of traversals identify a unique binary tree?
 *
 * APPROACH
 * In-order plus pre-order, or in-order plus post-order, or in-order plus level order give a unique tree (distinct values): in-order separates the left and right subtrees, the other traversal identifies the root. Pre-order plus post-order alone is **not** enough — e.g. a root with a single child has the same pre and post order whether the child is left or right. (It is enough for full binary trees.) The program shows two different trees with identical pre- and post-orders.
 *
 * COMPLEXITY: —
 *
 * Run: java Q044_UniqueBinaryTreeRequirements.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_UniqueBinaryTreeRequirements {
    static void pre(TreeNode n, List<Integer> o) { if (n == null) return; o.add(n.val); pre(n.left, o); pre(n.right, o); }
    static void post(TreeNode n, List<Integer> o) { if (n == null) return; post(n.left, o); post(n.right, o); o.add(n.val); }
    static void in(TreeNode n, List<Integer> o) { if (n == null) return; in(n.left, o); o.add(n.val); in(n.right, o); }

    public static void main(String[] args) {
        TreeNode a = tree(1, 2), b = tree(1, null, 2);
        List<Integer> pa = new ArrayList<>(), pb = new ArrayList<>(), qa = new ArrayList<>(), qb = new ArrayList<>(), ia = new ArrayList<>(), ib = new ArrayList<>();
        pre(a, pa); pre(b, pb); post(a, qa); post(b, qb); in(a, ia); in(b, ib);
        check(pa.equals(pb) && qa.equals(qb), true);                 // pre + post cannot tell them apart
        check(ia.equals(ib), false);                                  // in-order can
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
