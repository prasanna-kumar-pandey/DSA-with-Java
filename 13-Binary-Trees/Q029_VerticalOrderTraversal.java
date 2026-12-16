/*
 * Problem   : Vertical Order Traversal of Binary Tree
 * Sheets    : Striver A2Z #294 (Step 13.2: Medium Problems)
 * Practice  : https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
 *
 * QUESTION
 * Vertical order traversal: nodes grouped by column (root column 0, left −1, right +1) from left to right; inside a column by row; equal row and column sorted by value.
 *
 * APPROACH
 * DFS recording (column, row, value) in a TreeMap<column, TreeMap<row, PriorityQueue<value>>>, then read it out in order.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q029_VerticalOrderTraversal.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_VerticalOrderTraversal {
    static void dfs(TreeNode n, int col, int row, TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map) {
        if (n == null) return;
        map.computeIfAbsent(col, c -> new TreeMap<>()).computeIfAbsent(row, r -> new PriorityQueue<>()).offer(n.val);
        dfs(n.left, col - 1, row + 1, map);
        dfs(n.right, col + 1, row + 1, map);
    }

    static List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        dfs(root, 0, 0, map);
        List<List<Integer>> res = new ArrayList<>();
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {
            List<Integer> col = new ArrayList<>();
            for (PriorityQueue<Integer> pq : rows.values()) while (!pq.isEmpty()) col.add(pq.poll());
            res.add(col);
        }
        return res;
    }

    public static void main(String[] args) {
        check(verticalTraversal(tree(3, 9, 20, null, null, 15, 7)), List.of(List.of(9), List.of(3, 15), List.of(20), List.of(7)));
        check(verticalTraversal(tree(1, 2, 3, 4, 6, 5, 7)), List.of(List.of(4), List.of(2), List.of(1, 5, 6), List.of(3), List.of(7)));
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
