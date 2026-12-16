/*
 * Problem   : Asteroid Collision
 * Sheets    : Striver A2Z #218 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 * Practice  : https://leetcode.com/problems/asteroid-collision/
 *
 * QUESTION
 * Asteroids move right (positive) or left (negative) with size |value|. Colliding asteroids: the smaller explodes; equal sizes both explode. Return the final state.
 *
 * APPROACH
 * Stack of surviving asteroids. A left-moving asteroid collides with right-moving tops: pop smaller ones; if equal pop and drop it; if the top is bigger, drop it; if it survives, push it.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q041_AsteroidCollision.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_AsteroidCollision {
    static int[] collide(int[] a) {
        Deque<Integer> st = new ArrayDeque<>();
        for (int x : a) {
            boolean alive = true;
            while (alive && x < 0 && !st.isEmpty() && st.peek() > 0) {
                if (st.peek() < -x) st.pop();
                else { if (st.peek() == -x) st.pop(); alive = false; }
            }
            if (alive) st.push(x);
        }
        int[] res = new int[st.size()];
        for (int i = res.length - 1; i >= 0; i--) res[i] = st.pop();
        return res;
    }

    public static void main(String[] args) {
        check(collide(new int[]{5, 10, -5}), new int[]{5, 10});
        check(collide(new int[]{8, -8}), new int[]{});
        check(collide(new int[]{10, 2, -5}), new int[]{10});
        check(collide(new int[]{-2, -1, 1, 2}), new int[]{-2, -1, 1, 2});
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
