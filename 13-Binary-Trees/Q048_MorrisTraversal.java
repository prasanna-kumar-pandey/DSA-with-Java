/*
 * Problem   : Morris Preorder Traversal of a Binary Tree
 * Sheets    : Striver A2Z #310 (Step 13.3: Hard Problems) · Striver A2Z #311 (Step 13.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/binary-tree-inorder-traversal/
 *
 * QUESTION
 * In-order and pre-order traversal in O(1) extra space (no recursion, no stack) using Morris traversal.
 *
 * APPROACH
 * Threaded tree: for a node with a left child, find its in-order predecessor (rightmost node of the left subtree). If its right pointer is null, set it to the current node (a thread) and go left; if it already points to the current node, remove the thread, visit, and go right. Pre-order visits the node when creating the thread instead.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q048_MorrisTraversal.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q048_MorrisTraversal {
    static List<Integer> morris(TreeNode root, boolean preorder) {
        List<Integer> out = new ArrayList<>();
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left == null) { out.add(cur.val); cur = cur.right; continue; }
            TreeNode pred = cur.left;
            while (pred.right != null && pred.right != cur) pred = pred.right;
            if (pred.right == null) {
                pred.right = cur;                                  // create the thread
                if (preorder) out.add(cur.val);
                cur = cur.left;
            } else {
                pred.right = null;                                 // remove the thread
                if (!preorder) out.add(cur.val);
                cur = cur.right;
            }
        }
        return out;
    }

    public static void main(String[] args) {
        TreeNode t = tree(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9);
        check(morris(t, false), List.of(4, 2, 6, 5, 7, 1, 3, 9, 8));
        check(morris(t, true), List.of(1, 2, 4, 5, 6, 7, 3, 8, 9));
        check(levelOrder(t), "[1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9]");     // tree restored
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
