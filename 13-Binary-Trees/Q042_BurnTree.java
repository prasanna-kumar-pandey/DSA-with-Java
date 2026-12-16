/*
 * Problem   : Minimum time taken to BURN the Binary Tree from a Node
 * Sheets    : Striver A2Z #304 (Step 13.3: Hard Problems)
 *
 * QUESTION
 * A fire starts at a target node and spreads to adjacent nodes (children and parent) each second. Return the time to burn the whole tree.
 *
 * APPROACH
 * Parent map + BFS from the target; the number of BFS levels after the first is the answer.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q042_BurnTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_BurnTree {
    static void parents(TreeNode n, TreeNode p, Map<TreeNode, TreeNode> par) {
        if (n == null) return;
        par.put(n, p);
        parents(n.left, n, par);
        parents(n.right, n, par);
    }

    static int minTime(TreeNode root, int target) {
        Map<TreeNode, TreeNode> par = new HashMap<>();
        parents(root, null, par);
        TreeNode start = find(root, target);
        Set<TreeNode> seen = new HashSet<>(List.of(start));
        Deque<TreeNode> q = new ArrayDeque<>(List.of(start));
        int time = -1;
        while (!q.isEmpty()) {
            time++;
            for (int s = q.size(); s > 0; s--) {
                TreeNode n = q.poll();
                for (TreeNode nb : new TreeNode[]{n.left, n.right, par.get(n)}) if (nb != null && seen.add(nb)) q.offer(nb);
            }
        }
        return time;
    }

    public static void main(String[] args) {
        check(minTime(tree(1, 2, 3, 4, 5, null, 6, null, null, 7, 8, null, null, null, null), 8), 5);
        check(minTime(tree(1, 2, 3, null, 4, null, 5, null, null, null, 6), 4), 5);
        check(minTime(tree(1), 1), 0);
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
