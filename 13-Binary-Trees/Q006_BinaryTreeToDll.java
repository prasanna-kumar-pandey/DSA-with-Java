/*
 * Problem   : Convert Binary tree into Doubly Linked List
 * Sheets    : Love Babbar 450 #179 (Binary Trees)
 *
 * QUESTION
 * Convert a binary tree to a doubly linked list in place, in inorder order (left = prev, right = next). Return the head.
 *
 * APPROACH
 * Inorder traversal keeping the previously visited node: link prev.right = cur and cur.left = prev. The first visited node is the head.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q006_BinaryTreeToDll.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_BinaryTreeToDll {
    static TreeNode head, prev;

    static void convert(TreeNode cur) {
        if (cur == null) return;
        convert(cur.left);
        if (prev == null) head = cur; else { prev.right = cur; cur.left = prev; }
        prev = cur;
        convert(cur.right);
    }

    static TreeNode bToDLL(TreeNode root) { head = prev = null; convert(root); return head; }

    public static void main(String[] args) {
        TreeNode h = bToDLL(tree(10, 12, 15, 25, 30, 36));
        List<Integer> fwd = new ArrayList<>(), back = new ArrayList<>();
        TreeNode last = null;
        for (TreeNode c = h; c != null; c = c.right) { fwd.add(c.val); last = c; }
        for (TreeNode c = last; c != null; c = c.left) back.add(c.val);
        check(fwd, List.of(25, 12, 30, 10, 36, 15));
        check(back, List.of(15, 36, 10, 30, 12, 25));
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
