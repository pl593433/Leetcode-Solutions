# Search Insert Position (LeetCode #35)

Solutions for the **Search Insert Position** problem in Java, comparing a brute-force linear approach with an optimal binary search approach.

---

## Problem Statement

Given a sorted array of distinct integers `nums` and a `target` value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

* **Constraint:** You must write an algorithm with \(O(\log n)\) runtime complexity.

### Examples
```text
Input: nums =, target = 5  -> Output: 2
Input: nums =, target = 2  -> Output: 1
Input: nums =, target = 7  -> Output: 4
Input: nums =, target = 0  -> Output: 0
```

---

## Approaches & Complexity

| Approach | File | Time Complexity | Space Complexity | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **1. Linear Search** | `Searchinsertposition1.java` | $O(n)$ | $O(1)$ | Simple brute-force; counts elements smaller than `target`. |
| **2. Binary Search** | `Searchinsertposition2.java` | $O(\log n)$ | $O(1)$ | **Optimal.** Meets the problem's runtime constraint. |

---

## Approach Breakdown

### 1. Linear Search (`Searchinsertposition1.java`)
Iterates through the array and tracks how many elements are strictly less than `target`. If an exact match is found, its index is returned immediately; otherwise, the final count represents the insertion index.

### 2. Binary Search (`Searchinsertposition2.java`)
Uses two pointers (`left` and `right`) to repeatedly halve the search space:
* Calculates `mid = left + (right - left) / 2` to prevent integer overflow.
* Returns `mid` immediately if `nums[mid] == target`.
* When the loop terminates without a match (`left > right`), `left` naturally points to the exact insertion index.

---

## How to Run

1. **Compile the files:**
   ```bash
   javac Searchinsertposition1.java Searchinsertposition2.java
   ```
2. **Execute either version:**
   ```bash
   java Searchinsertposition1
   java Searchinsertposition2
   ```
