/*
 * Problem   : Inorder Successor/Predecessor in BST
 * Sheets    : Striver A2Z #324 (Step 14.2: Practice Problems) · Love Babbar 450 #200 (Binary Search Trees)
 * Practice  : https://leetcode.com/problems/inorder-successor-in-bst/
 *
 * QUESTION
 * Find the in-order successor (smallest value greater than key) and predecessor (largest value smaller than key) in a BST.
 *
 * APPROACH
 * Successor: walk down; when the node is greater than key record it and go left, else go right. Predecessor: mirror.
 *
 * COMPLEXITY: Time O(h), Space O(1)
 *
 * Run: java Q022_SuccessorPredecessorBst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_SuccessorPredecessorBst {
    static int successor(TreeNode r, int key) {
        int ans = -1;
        while (r != null) { if (r.val > key) { ans = r.val; r = r.left; } else r = r.right; }
        return ans;
    }

    static int predecessor(TreeNode r, int key) {
        int ans = -1;
        while (r != null) { if (r.val < key) { ans = r.val; r = r.right; } else r = r.left; }
        return ans;
    }

    public static void main(String[] args) {
        TreeNode t = tree(50, 30, 70, 20, 40, 60, 80);
        check(successor(t, 65), 70);
        check(predecessor(t, 65), 60);
        check(successor(t, 80), -1);
        check(predecessor(t, 20), -1);
        check(successor(t, 40), 50);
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
