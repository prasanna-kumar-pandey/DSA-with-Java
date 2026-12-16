/*
 * Problem   : Boundary Traversal of Binary Tree
 * Sheets    : Striver A2Z #293 (Step 13.2: Medium Problems) · Love Babbar 450 #177 (Binary Trees)
 * Practice  : https://leetcode.com/problems/boundary-of-binary-tree/
 *
 * QUESTION
 * Return the boundary of a tree anticlockwise: the root, the left boundary (excluding leaves), all leaves left to right, then the right boundary bottom-up (excluding leaves).
 *
 * APPROACH
 * Three helpers. Left boundary: from root.left keep going left (or right if there is no left), adding non-leaves. Leaves: any DFS. Right boundary: from root.right going right (or left), collected then reversed.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q027_BoundaryTraversal.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_BoundaryTraversal {
    static boolean isLeaf(TreeNode n) { return n.left == null && n.right == null; }

    static void leaves(TreeNode n, List<Integer> out) {
        if (n == null) return;
        if (isLeaf(n)) { out.add(n.val); return; }
        leaves(n.left, out);
        leaves(n.right, out);
    }

    static List<Integer> boundary(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        if (!isLeaf(root)) res.add(root.val);
        for (TreeNode c = root.left; c != null; c = c.left != null ? c.left : c.right) if (!isLeaf(c)) res.add(c.val);
        leaves(root, res);
        List<Integer> right = new ArrayList<>();
        for (TreeNode c = root.right; c != null; c = c.right != null ? c.right : c.left) if (!isLeaf(c)) right.add(c.val);
        Collections.reverse(right);
        res.addAll(right);
        return res;
    }

    public static void main(String[] args) {
        check(boundary(tree(1, null, 2, 3, 4)), List.of(1, 3, 4, 2));
        check(boundary(tree(1, 2, 3, 4, 5, 6, null, null, null, 7, 8, 9, 10)), List.of(1, 2, 4, 7, 8, 9, 10, 6, 3));
        check(boundary(tree(1)), List.of(1));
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
