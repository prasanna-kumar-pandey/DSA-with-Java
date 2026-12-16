/*
 * Problem   : Find the median of BST in O(n) time and O(1) space
 * Sheets    : Love Babbar 450 #211 (Binary Search Trees)
 *
 * QUESTION
 * Find the median of a BST in O(n) time and O(1) extra space.
 *
 * APPROACH
 * Morris inorder traversal (threads instead of a stack). First pass counts the nodes; second pass stops at the middle position(s) of the inorder sequence; average the two middles for an even count.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q008_MedianBstMorris.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_MedianBstMorris {
    interface Visit { boolean accept(TreeNode n); }      // return true to stop early

    static void morris(TreeNode root, Visit v) {
        TreeNode cur = root;
        boolean stop = false;
        while (cur != null) {
            if (cur.left == null) {
                if (!stop) stop = v.accept(cur);
                cur = cur.right;
            } else {
                TreeNode pre = cur.left;
                while (pre.right != null && pre.right != cur) pre = pre.right;
                if (pre.right == null) { pre.right = cur; cur = cur.left; }
                else { pre.right = null; if (!stop) stop = v.accept(cur); cur = cur.right; }
            }
        }                                                 // always finishes, so every thread is removed
    }

    static double findMedian(TreeNode root) {
        int[] count = {0};
        morris(root, n -> { count[0]++; return false; });
        int k1 = (count[0] - 1) / 2, k2 = count[0] / 2;
        int[] seen = {0};
        double[] sum = {0};
        morris(root, n -> {
            if (seen[0] == k1) sum[0] += n.val;
            if (seen[0] == k2) sum[0] += n.val;
            seen[0]++;
            return seen[0] > k2;
        });
        return sum[0] / 2;
    }

    public static void main(String[] args) {
        TreeNode odd = tree(6, 3, 8, 1, 4, 7, 9);
        checkNear(findMedian(odd), 6.0);
        check(levelOrder(odd), "[6, 3, 8, 1, 4, 7, 9]");       // tree restored after Morris
        checkNear(findMedian(tree(6, 3, 8, 1, 4, 7)), 5.0);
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
