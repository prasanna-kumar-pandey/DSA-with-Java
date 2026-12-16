/*
 * Problem   : Convert a normal BST into a Balanced BST
 * Sheets    : Love Babbar 450 #206 (Binary Search Trees)
 *
 * QUESTION
 * Convert an unbalanced BST into a balanced BST with the same values.
 *
 * APPROACH
 * Inorder gives the sorted values; build a balanced tree by taking the middle as the root and recursing on both halves.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q006_BalanceBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_BalanceBst {
    static void inorder(TreeNode n, List<TreeNode> l) { if (n == null) return; inorder(n.left, l); l.add(n); inorder(n.right, l); }

    static TreeNode build(List<TreeNode> l, int lo, int hi) {
        if (lo > hi) return null;
        int mid = (lo + hi) / 2;
        TreeNode root = l.get(mid);
        root.left = build(l, lo, mid - 1);
        root.right = build(l, mid + 1, hi);
        return root;
    }

    static TreeNode balance(TreeNode root) { List<TreeNode> l = new ArrayList<>(); inorder(root, l); return build(l, 0, l.size() - 1); }

    static int height(TreeNode n) { return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right)); }

    public static void main(String[] args) {
        check(levelOrder(balance(tree(30, 20, null, 10))), "[20, 10, 30]");
        TreeNode b = balance(tree(4, 3, null, 2, null, 1));
        check(levelOrder(b), "[2, 1, 3, null, null, null, 4]");
        check(height(b), 3);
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
