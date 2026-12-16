/*
 * Problem   : Delete a Node in Binary Search Tree
 * Sheets    : Striver A2Z #319 (Step 14.2: Practice Problems) · Love Babbar 450 #198 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/delete-node-in-a-bst/
 *
 * QUESTION
 * Delete the node with a given key from a BST.
 *
 * APPROACH
 * Find the node. No left child → replace it by its right child (and vice versa). Two children → copy the in-order successor's value (minimum of the right subtree) into it and delete that successor from the right subtree.
 *
 * COMPLEXITY: Time O(h), Space O(h)
 *
 * Run: java Q013_DeleteBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_DeleteBst {
    static TreeNode delete(TreeNode r, int key) {
        if (r == null) return null;
        if (key < r.val) r.left = delete(r.left, key);
        else if (key > r.val) r.right = delete(r.right, key);
        else {
            if (r.left == null) return r.right;
            if (r.right == null) return r.left;
            TreeNode s = r.right;
            while (s.left != null) s = s.left;
            r.val = s.val;
            r.right = delete(r.right, s.val);
        }
        return r;
    }

    static void in(TreeNode n, List<Integer> o) { if (n == null) return; in(n.left, o); o.add(n.val); in(n.right, o); }

    public static void main(String[] args) {
        TreeNode t = delete(tree(5, 3, 6, 2, 4, null, 7), 3);
        List<Integer> o = new ArrayList<>();
        in(t, o);
        check(o, List.of(2, 4, 5, 6, 7));
        check(levelOrder(t), "[5, 4, 6, 2, null, null, 7]");
        check(levelOrder(delete(tree(5, 3, 6, 2, 4, null, 7), 0)), "[5, 3, 6, 2, 4, null, 7]");
        check(levelOrder(delete(tree(5), 5)), "[]");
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
