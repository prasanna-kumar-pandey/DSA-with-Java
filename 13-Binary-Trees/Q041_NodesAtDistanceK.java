/*
 * Problem   : Print all the Nodes at a distance of K in a Binary Tree
 * Sheets    : Striver A2Z #303 (Step 13.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/
 *
 * QUESTION
 * Return all node values at distance k from a target node.
 *
 * APPROACH
 * Record each node's parent with a DFS. Then BFS from the target over neighbours (left, right, parent) with a visited set, k levels deep.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q041_NodesAtDistanceK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_NodesAtDistanceK {
    static void parents(TreeNode n, TreeNode p, Map<TreeNode, TreeNode> par) {
        if (n == null) return;
        par.put(n, p);
        parents(n.left, n, par);
        parents(n.right, n, par);
    }

    static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> par = new HashMap<>();
        parents(root, null, par);
        Set<TreeNode> seen = new HashSet<>(List.of(target));
        Deque<TreeNode> q = new ArrayDeque<>(List.of(target));
        for (int d = 0; d < k && !q.isEmpty(); d++) {
            for (int s = q.size(); s > 0; s--) {
                TreeNode n = q.poll();
                for (TreeNode nb : new TreeNode[]{n.left, n.right, par.get(n)})
                    if (nb != null && seen.add(nb)) q.offer(nb);
            }
        }
        List<Integer> res = new ArrayList<>();
        for (TreeNode n : q) res.add(n.val);
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        TreeNode t = tree(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        check(distanceK(t, find(t, 5), 2), List.of(1, 4, 7));
        check(distanceK(t, find(t, 3), 0), List.of(3));
        check(distanceK(tree(1), find(tree(1), 1), 3), List.of());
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
