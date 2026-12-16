/*
 * Problem   : Introduction to Trees
 * Sheets    : Striver A2Z #274 (Step 13.1: Traversals) · Striver A2Z #275 (Step 13.1: Traversals) · Striver A2Z #276 (Step 13.1: Traversals)
 * Practice  : https://takeuforward.org/binary-tree/introduction-to-trees/
 *
 * QUESTION
 * Introduction to trees and how to represent a binary tree in Java (and how the C++ representation with pointers maps to Java references).
 *
 * APPROACH
 * A node class with `val`, `left`, `right`; `null` means no child. In C++ the same node is `struct Node { int data; Node* left; Node* right; }` created with `new`. Count nodes, leaves and the maximum number of nodes at level L (2^L) and in a tree of height h (2^h − 1).
 *
 * COMPLEXITY: Building O(n)
 *
 * Run: java Q001_TreeIntroduction.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_TreeIntroduction {
    static int countNodes(TreeNode r) { return r == null ? 0 : 1 + countNodes(r.left) + countNodes(r.right); }
    static int countLeaves(TreeNode r) { return r == null ? 0 : (r.left == null && r.right == null ? 1 : countLeaves(r.left) + countLeaves(r.right)); }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);                     // manual construction
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        check(levelOrder(root), "[1, 2, 3, null, 5]");
        TreeNode t = tree(1, 2, 3, 4, 5, null, 6);
        check(countNodes(t), 6);
        check(countLeaves(t), 3);
        check(1 << 3, 8);                                    // at most 2^3 nodes on level 3 (root = level 0)
        check((1 << 4) - 1, 15);                             // a perfect tree of height 4 has 15 nodes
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
