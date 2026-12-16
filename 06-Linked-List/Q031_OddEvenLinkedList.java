/*
 * Problem   : Segrregate odd and even nodes in LL
 * Sheets    : Striver A2Z #139 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #159 (LinkedList)
 * Practice  : https://leetcode.com/problems/odd-even-linked-list/
 *
 * QUESTION
 * (a) LeetCode: group all nodes at odd positions first, then the nodes at even positions, keeping their relative order. (b) Love Babbar (GFG): put all nodes with even values before nodes with odd values, keeping the order inside each group.
 *
 * APPROACH
 * (a) Two chains odd and even; walk with odd.next = even.next and even.next = odd.next; finally connect the odd tail to the even head. (b) Same idea with two dummy lists chosen by value parity.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q031_OddEvenLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_OddEvenLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node oddEvenByPosition(Node head) {
        if (head == null) return null;
        Node odd = head, even = head.next, evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    static Node evenValuesFirst(Node head) {
        Node ed = new Node(0), od = new Node(0), e = ed, o = od;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.val % 2 == 0) { e.next = cur; e = cur; } else { o.next = cur; o = cur; }
        }
        o.next = null;
        e.next = od.next;
        return ed.next;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(oddEvenByPosition(build(1, 2, 3, 4, 5))), List.of(1, 3, 5, 2, 4));
        check(toList(oddEvenByPosition(build(2, 1, 3, 5, 6, 4, 7))), List.of(2, 3, 6, 7, 1, 5, 4));
        check(toList(evenValuesFirst(build(17, 15, 8, 9, 2, 4, 6))), List.of(8, 2, 4, 6, 17, 15, 9));
        check(toList(evenValuesFirst(build(1, 3, 5))), List.of(1, 3, 5));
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
