/*
 * Problem   : Top View of Binary Tree
 * Sheets    : Striver A2Z #295 (Step 13.2: Medium Problems) · Love Babbar 450 #172 (Binary Trees)
 * Practice  : https://takeuforward.org/data-structure/top-view-of-a-binary-tree/
 *
 * QUESTION
 * Return the top view: the first node seen in each vertical column from left to right when looking from above.
 *
 * APPROACH
 * BFS with column numbers (so the highest node of a column is met first); store a column's value only the first time; read the TreeMap in order.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q031_TopView.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_TopView {
    static List<Integer> topView(TreeNode root) {
        TreeMap<Integer, Integer> first = new TreeMap<>();
        Deque<Object[]> q = new ArrayDeque<>();
        if (root != null) q.offer(new Object[]{root, 0});
        while (!q.isEmpty()) {
            Object[] p = q.poll();
            TreeNode n = (TreeNode) p[0];
            int col = (int) p[1];
            first.putIfAbsent(col, n.val);
            if (n.left != null) q.offer(new Object[]{n.left, col - 1});
            if (n.right != null) q.offer(new Object[]{n.right, col + 1});
        }
        return new ArrayList<>(first.values());
    }

    public static void main(String[] args) {
        check(topView(tree(1, 2, 3, 4, 5, 6, 7)), List.of(4, 2, 1, 3, 7));
        check(topView(tree(10, 20, 30, 40, 60, 90, 100)), List.of(40, 20, 10, 30, 100));
        check(topView(tree(1, 2, 3, null, 4, null, null, null, 5, null, 6)), List.of(2, 1, 3, 6));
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
