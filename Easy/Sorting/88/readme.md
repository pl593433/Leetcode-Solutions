# Merge Sorted Array (Java)

A clean and optimal Java implementation of the **Merge Sorted Array** problem (LeetCode #88) using an in-place, two-pointer approach.

## Problem Overview

Given two integer arrays `nums1` and `nums2` sorted in non-decreasing order, and two integers `m` and `n` representing the number of initialized elements in `nums1` and `nums2` respectively, merge `nums2` into `nums1` as one sorted array.

* `nums1` has a total length of `m + n`, where the first `m` elements hold the values to be merged, and the last `n` elements are set to `0` as placeholders.
* The final sorted array is stored directly inside `nums1`.

## How It Works

Instead of merging from the front—which would require shifting elements in `nums1`—this algorithm fills `nums1` **from back to front**:

1. **Initialize Three Pointers:**
   * `i = m - 1`: Points to the last valid element in `nums1`.
   * `j = n - 1`: Points to the last element in `nums2`.
   * `k = m + n - 1`: Points to the very end of `nums1`.
2. **Compare and Place:** Compare `nums1[i]` and `nums2[j]`, placing the larger value at `nums1[k]`, then decrement the corresponding pointers.
3. **Handle Remaining Elements:** Continue until all elements from `nums2` (`j >= 0`) have been placed. Any remaining elements in `nums1` are already in their correct sorted positions.

## Complexity Analysis

* **Time Complexity:** `O(m + n)` — Each element from both arrays is visited and placed at most once.
* **Space Complexity:** `O(1)` — The merge is performed completely in-place without allocating extra memory.

## Prerequisites

* Java Development Kit (JDK) 8 or higher installed on your system.

## How to Run

1. Save the source code as `Main.java`.
2. Open a terminal or command prompt in the file's directory and compile the program:
   ```bash
   javac Main.java
   ```
3. Run the compiled class:
   ```bash
   java Main
   ```

## Example Output

```text
Merged Array: [1, 2, 2, 3, 5, 6]
```
