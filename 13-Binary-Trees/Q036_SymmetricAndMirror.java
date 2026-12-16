/*
 * Problem   : Symmetric Binary Tree
 * Sheets    : Striver A2Z #298 (Step 13.2: Medium Problems) · Love Babbar 450 #166 (Binary Trees) · Love Babbar 450 #186 (Binary Trees)
 * Practice  : https://leetcode.com/problems/symmetric-tree/
 *
 * QUESTION
 * (a) Is a tree symmetric around its centre? (b) Are two trees mirror images of each other? (c) Convert a tree into its mirror.
 *
 * APPROACH
 * (a) is (b) applied to root.left and root.right: mirror(a, b) = both null, or equal values and mirror(a.left, b.right) and mirror(a.right, b.left). (c) Swap the children of every node recursively.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q036_SymmetricAndMirror.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_SymmetricAndMirror {
    static boolean areMirrors(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && areMirrors(a.left, b.right) && areMirrors(a.right, b.left);
    }

    static boolean isSymmetric(TreeNode root) { return root == null || areMirrors(root.left, root.right); }

    static TreeNode mirror(TreeNode n) {
        if (n == null) return null;
        TreeNode l = mirror(n.left);
        n.left = mirror(n.right);
        n.right = l;
        return n;
    }

    public static void main(String[] args) {
        check(isSymmetric(tree(1, 2, 2, 3, 4, 4, 3)), true);
        check(isSymmetric(tree(1, 2, 2, null, 3, null, 3)), false);
        check(areMirrors(tree(1, 2, 3), tree(1, 3, 2)), true);
        check(levelOrder(mirror(tree(1, 2, 3, 4, 5))), "[1, 3, 2, null, null, 5, 4]");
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
