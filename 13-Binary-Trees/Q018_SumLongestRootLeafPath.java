/*
 * Problem   : Sum of Nodes on the Longest path from root to leaf node
 * Sheets    : Love Babbar 450 #187 (Binary Trees)
 *
 * QUESTION
 * Among the longest root-to-leaf paths, return the largest sum of node values.
 *
 * APPROACH
 * DFS carrying (length, sum); at a leaf compare by length first, then by sum.
 *
 * COMPLEXITY: Time O(n), Space O(height)
 *
 * Run: java Q018_SumLongestRootLeafPath.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_SumLongestRootLeafPath {
    static int bestLen, bestSum;

    static void dfs(TreeNode n, int len, int sum) {
        if (n == null) return;
        len++; sum += n.val;
        if (n.left == null && n.right == null) {
            if (len > bestLen || (len == bestLen && sum > bestSum)) { bestLen = len; bestSum = sum; }
            return;
        }
        dfs(n.left, len, sum);
        dfs(n.right, len, sum);
    }

    static int sumOfLongRootToLeafPath(TreeNode root) { bestLen = 0; bestSum = Integer.MIN_VALUE; dfs(root, 0, 0); return root == null ? 0 : bestSum; }

    public static void main(String[] args) {
        check(sumOfLongRootToLeafPath(tree(4, 2, 5, 7, 1, 2, 3, null, null, 6)), 13);
        check(sumOfLongRootToLeafPath(tree(1, 2, 3, 4, 5, 6, 7)), 11);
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
