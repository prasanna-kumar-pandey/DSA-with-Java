/*
 * Problem   : Level order Traversal / Level order traversal in spiral form
 * Sheets    : Striver A2Z #281 (Step 13.1: Traversals) · Love Babbar 450 #162 (Binary Trees) · Love Babbar 450 #163 (Binary Trees)
 * Practice  : https://leetcode.com/problems/binary-tree-level-order-traversal/
 *
 * QUESTION
 * Return the level order traversal as a list of levels; also the reverse level order (bottom level first, Love Babbar #163) and the spiral (zigzag) order.
 *
 * APPROACH
 * BFS processing one level at a time (the queue size at the start of a level). Reverse level order: collect levels and reverse the list (or prepend). Spiral: reverse every second level.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q011_LevelOrderTraversal.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_LevelOrderTraversal {
    static List<List<Integer>> levels(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        if (root != null) q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> lvl = new ArrayList<>();
            for (int s = q.size(); s > 0; s--) {
                TreeNode n = q.poll();
                lvl.add(n.val);
                if (n.left != null) q.offer(n.left);
                if (n.right != null) q.offer(n.right);
            }
            res.add(lvl);
        }
        return res;
    }

    static List<List<Integer>> reverseLevels(TreeNode root) { List<List<Integer>> l = levels(root); Collections.reverse(l); return l; }

    static List<Integer> spiral(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        List<List<Integer>> l = levels(root);
        for (int i = 0; i < l.size(); i++) {
            List<Integer> lvl = new ArrayList<>(l.get(i));
            if (i % 2 == 0) Collections.reverse(lvl);                 // GFG spiral starts right-to-left at the root level
            out.addAll(lvl);
        }
        return out;
    }

    public static void main(String[] args) {
        TreeNode t = tree(3, 9, 20, null, null, 15, 7);
        check(levels(t), List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        check(reverseLevels(t), List.of(List.of(15, 7), List.of(9, 20), List.of(3)));
        check(spiral(tree(1, 2, 3, 7, 6, 5, 4)), List.of(1, 2, 3, 4, 5, 6, 7));
        check(levels(null), List.of());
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
