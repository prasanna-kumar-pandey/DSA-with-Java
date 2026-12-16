/*
 * Problem   : Root to Node Path in Binary Tree
 * Sheets    : Striver A2Z #299 (Step 13.3: Hard Problems)
 * Practice  : https://takeuforward.org/data-structure/print-root-to-node-path-in-a-binary-tree/
 *
 * QUESTION
 * Return the path of values from the root to the node with value x (values are unique), and also all root-to-leaf paths.
 *
 * APPROACH
 * DFS adding the node to the path; return true if it is x or x is found in a subtree; otherwise remove it (backtrack). For all leaf paths record the path at each leaf.
 *
 * COMPLEXITY: Time O(n), Space O(h)
 *
 * Run: java Q037_RootToNodePath.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_RootToNodePath {
    static boolean path(TreeNode n, int x, List<Integer> p) {
        if (n == null) return false;
        p.add(n.val);
        if (n.val == x || path(n.left, x, p) || path(n.right, x, p)) return true;
        p.remove(p.size() - 1);
        return false;
    }

    static void leafPaths(TreeNode n, String sofar, List<String> out) {
        if (n == null) return;
        String s = sofar.isEmpty() ? String.valueOf(n.val) : sofar + "->" + n.val;
        if (n.left == null && n.right == null) { out.add(s); return; }
        leafPaths(n.left, s, out);
        leafPaths(n.right, s, out);
    }

    public static void main(String[] args) {
        TreeNode t = tree(1, 2, 3, 4, 5, null, null, null, null, 6, 7);
        List<Integer> p = new ArrayList<>();
        check(path(t, 7, p), true);
        check(p, List.of(1, 2, 5, 7));
        List<String> all = new ArrayList<>();
        leafPaths(tree(1, 2, 3, null, 5), "", all);
        check(all, List.of("1->2->5", "1->3"));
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
