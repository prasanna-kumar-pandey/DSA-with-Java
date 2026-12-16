# 02. Sorting Techniques

_Selection, bubble, insertion, merge and quick sort (iterative and recursive)._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Selection Sort | Striver #31 | [`Q001_SelectionSort.java`](Q001_SelectionSort.java) |
| 2 | Bubble Sort | Striver #32 | [`Q002_BubbleSort.java`](Q002_BubbleSort.java) |
| 3 | Insertion Sort | Striver #33 | [`Q003_InsertionSort.java`](Q003_InsertionSort.java) |
| 4 | Merge Sort | Striver #34 | [`Q004_MergeSort.java`](Q004_MergeSort.java) |
| 5 | Recursive Bubble Sort | Striver #35 | [`Q005_RecursiveBubbleSort.java`](Q005_RecursiveBubbleSort.java) |
| 6 | Recursive Insertion Sort | Striver #36 | [`Q006_RecursiveInsertionSort.java`](Q006_RecursiveInsertionSort.java) |
| 7 | Quick Sort | Striver #37 | [`Q007_QuickSort.java`](Q007_QuickSort.java) |

## 📘 Concepts

| Algorithm | Best | Average | Worst | Space | Stable |
|-----------|------|---------|-------|-------|--------|
| Selection | n² | n² | n² | 1 | no |
| Bubble | n (already sorted, with the swap flag) | n² | n² | 1 | yes |
| Insertion | n | n² | n² | 1 | yes |
| Merge | n log n | n log n | n log n | n | yes |
| Quick | n log n | n log n | n² (bad pivots) | log n stack | no |
**Stable** = equal elements keep their order. Java's `Arrays.sort(int[])` is a dual-pivot quick sort; `Arrays.sort(Object[])` and `Collections.sort` are a stable merge sort (TimSort). Every sort here is tested against `Arrays.sort` on random arrays.

## 📝 Questions in detail

### 1. Selection Sort  ·  Striver #31

Sort an array in increasing order with selection sort.

**Approach:** For each position i, find the minimum of a[i..n-1] and swap it into position i. After pass i, the first i + 1 elements are final.

**Complexity:** Time O(n²) always, Space O(1)  ·  **Code:** [`Q001_SelectionSort.java`](Q001_SelectionSort.java)

### 2. Bubble Sort  ·  Striver #32

Sort an array with bubble sort, stopping early if the array becomes sorted.

**Approach:** Repeatedly swap adjacent out-of-order pairs; after pass i the largest i + 1 elements have "bubbled" to the end. If a pass makes no swap, the array is sorted — this makes the best case O(n).

**Complexity:** Time O(n²) worst, O(n) best; Space O(1)  ·  **Code:** [`Q002_BubbleSort.java`](Q002_BubbleSort.java)

### 3. Insertion Sort  ·  Striver #33

Sort an array with insertion sort.

**Approach:** Take each element and shift the larger elements of the sorted prefix one place right until its correct spot is found — like sorting playing cards in your hand. Very fast for nearly sorted arrays.

**Complexity:** Time O(n²) worst, O(n) best; Space O(1); stable  ·  **Code:** [`Q003_InsertionSort.java`](Q003_InsertionSort.java)

### 4. Merge Sort  ·  Striver #34

Sort an array with merge sort.

**Approach:** Divide the array into two halves, sort each half recursively, then merge the two sorted halves with two pointers into a temporary array. The recursion has log n levels and each level does O(n) merging work.

**Complexity:** Time O(n log n) always, Space O(n); stable  ·  **Code:** [`Q004_MergeSort.java`](Q004_MergeSort.java)

### 5. Recursive Bubble Sort  ·  Striver #35

Implement bubble sort recursively.

**Approach:** One pass of bubbling moves the largest element of a[0..n-1] to index n - 1; then recursively sort the first n - 1 elements. Base case n == 1. Stop early when a pass makes no swap.

**Complexity:** Time O(n²), Space O(n) stack  ·  **Code:** [`Q005_RecursiveBubbleSort.java`](Q005_RecursiveBubbleSort.java)

### 6. Recursive Insertion Sort  ·  Striver #36

Implement insertion sort recursively.

**Approach:** insert(a, i): place a[i] into the already sorted prefix a[0..i-1] by shifting, then call insert(a, i + 1). Base case: i == n.

**Complexity:** Time O(n²), Space O(n) stack  ·  **Code:** [`Q006_RecursiveInsertionSort.java`](Q006_RecursiveInsertionSort.java)

### 7. Quick Sort  ·  Striver #37

Sort an array with quick sort.

**Approach:** Pick a pivot, partition so that smaller elements go left and larger go right (the pivot lands in its final place), then sort both sides recursively. A random pivot avoids the O(n²) worst case on already sorted input. This uses Hoare-style partitioning around a random pivot value.

**Complexity:** Time O(n log n) average, O(n²) worst; Space O(log n) stack  ·  **Code:** [`Q007_QuickSort.java`](Q007_QuickSort.java)

---

[🏠 Home](../README.md)
