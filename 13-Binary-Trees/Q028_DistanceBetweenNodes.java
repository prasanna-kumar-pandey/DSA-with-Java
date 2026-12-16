/*
 * Problem   : Find distance between 2 nodes in a Binary tree
 * Sheets    : Love Babbar 450 #193 (Binary Trees)
 *
 * QUESTION
 * Find the number of edges between two given nodes of a binary tree (values are distinct).
 *
 * APPROACH
 * dist(a, b) = depth(a) + depth(b) − 2·depth(LCA). Find the LCA, then the depth of each node below it.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q028_DistanceBetweenNodes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_DistanceBetweenNodes {
    static TreeNode lca(TreeNode n, int a, int b) {
        if (n == null || n.val == a || n.val == b) return n;
        TreeNode l = lca(n.left, a, b), r = lca(n.right, a, b);
        return l != null && r != null ? n : (l != null ? l : r);
    }

    static int depth(TreeNode n, int v, int d) {
        if (n == null) return -1;
        if (n.val == v) return d;
        int l = depth(n.left, v, d + 1);
        return l != -1 ? l : depth(n.right, v, d + 1);
    }

    static int findDist(TreeNode root, int a, int b) {
        TreeNode l = lca(root, a, b);
        return depth(l, a, 0) + depth(l, b, 0);
    }

    public static void main(String[] args) {
        check(findDist(tree(1, 2, 3), 2, 3), 2);
        check(findDist(tree(11, 22, 33, 44, 55, 66, 77), 77, 22), 3);
        check(findDist(tree(1, 2, 3, 4), 4, 2), 1);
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
