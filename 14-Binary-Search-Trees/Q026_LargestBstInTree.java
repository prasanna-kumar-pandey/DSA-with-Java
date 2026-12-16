/*
 * Problem   : Largest BST in Binary Tree
 * Sheets    : Striver A2Z #328 (Step 14.2: Practice Problems) · Love Babbar 450 #217 (Binary Search Trees)
 *
 * QUESTION
 * Return the size of the largest subtree of a binary tree that is a BST.
 *
 * APPROACH
 * Post-order returning (min, max, size) for each subtree. A node forms a BST if left.max < node < right.min; then size = left + right + 1 and the range widens. Otherwise return an impossible range (min = −∞, max = +∞) so no ancestor can be a BST, carrying the best size up.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q026_LargestBstInTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_LargestBstInTree {
    static int best;

    static long[] post(TreeNode n) {                 // {min, max, size}
        if (n == null) return new long[]{Long.MAX_VALUE, Long.MIN_VALUE, 0};
        long[] l = post(n.left), r = post(n.right);
        if (l[1] < n.val && n.val < r[0]) {
            long size = l[2] + r[2] + 1;
            best = (int) Math.max(best, size);
            return new long[]{Math.min(l[0], n.val), Math.max(r[1], n.val), size};
        }
        return new long[]{Long.MIN_VALUE, Long.MAX_VALUE, 0};
    }

    static int largestBst(TreeNode root) { best = 0; post(root); return best; }

    public static void main(String[] args) {
        check(largestBst(tree(10, 5, 15, 1, 8, null, 7)), 3);
        check(largestBst(tree(5, 2, 4, 1, 3)), 3);
        check(largestBst(tree(6, 6, 3, null, 2, 9, 3, null, 8, 8, 2)), 2);
        check(largestBst(tree(4, 2, 6, 1, 3, 5, 7)), 7);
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
