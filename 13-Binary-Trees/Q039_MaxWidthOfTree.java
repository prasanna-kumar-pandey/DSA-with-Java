/*
 * Problem   : Maximum width of a Binary Tree
 * Sheets    : Striver A2Z #301 (Step 13.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/maximum-width-of-binary-tree/
 *
 * QUESTION
 * Return the maximum width over all levels, where width counts the positions between the leftmost and rightmost non-null nodes (including nulls in between, as in a complete tree).
 *
 * APPROACH
 * BFS with positions: left child 2i, right child 2i + 1. Normalise by subtracting the first position of the level to avoid overflow; width = last − first + 1.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q039_MaxWidthOfTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_MaxWidthOfTree {
    static int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int best = 0;
        Deque<Object[]> q = new ArrayDeque<>();
        q.offer(new Object[]{root, 0L});
        while (!q.isEmpty()) {
            int size = q.size();
            long first = (long) q.peek()[1], last = first;
            for (int i = 0; i < size; i++) {
                Object[] p = q.poll();
                TreeNode n = (TreeNode) p[0];
                long pos = (long) p[1] - first;
                last = pos;
                if (n.left != null) q.offer(new Object[]{n.left, 2 * pos});
                if (n.right != null) q.offer(new Object[]{n.right, 2 * pos + 1});
            }
            best = (int) Math.max(best, last + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        check(widthOfBinaryTree(tree(1, 3, 2, 5, 3, null, 9)), 4);
        check(widthOfBinaryTree(tree(1, 3, 2, 5, null, null, 9, 6, null, 7)), 7);
        check(widthOfBinaryTree(tree(1, 3, 2, 5)), 2);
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
