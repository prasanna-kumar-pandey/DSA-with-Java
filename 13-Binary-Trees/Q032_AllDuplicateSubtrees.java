/*
 * Problem   : Find all Duplicate subtrees in a Binary tree [ IMP ]
 * Sheets    : Love Babbar 450 #195 (Binary Trees)
 *
 * QUESTION
 * Find all duplicate subtrees (return one root of each kind, shown here as the subtree's level order).
 *
 * APPROACH
 * Serialise every subtree in postorder and count the serialisations; when a count reaches 2 record that subtree.
 *
 * COMPLEXITY: Time O(n²) worst (string building), Space O(n²)
 *
 * Run: java Q032_AllDuplicateSubtrees.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_AllDuplicateSubtrees {
    static String ser(TreeNode n, Map<String, Integer> cnt, List<TreeNode> out) {
        if (n == null) return "#";
        String s = ser(n.left, cnt, out) + "," + ser(n.right, cnt, out) + "," + n.val;
        if (cnt.merge(s, 1, Integer::sum) == 2) out.add(n);
        return s;
    }

    static List<String> duplicates(TreeNode root) {
        List<TreeNode> out = new ArrayList<>();
        ser(root, new HashMap<>(), out);
        List<String> res = new ArrayList<>();
        for (TreeNode n : out) res.add(levelOrder(n));
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        check(duplicates(tree(1, 2, 3, 4, null, 2, 4, null, null, 4)), List.of("[2, 4]", "[4]"));
        check(duplicates(tree(2, 1, 1)), List.of("[1]"));
        check(duplicates(tree(1, 2, 3)), List.of());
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
