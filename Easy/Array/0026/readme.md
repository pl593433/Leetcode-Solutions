# 26. Remove Duplicates from Sorted Array

## Problem Statement
Given an integer array `nums` sorted in **non-decreasing order**, remove the duplicates **in-place** such that each unique element appears only **once**. The relative order of the elements should be kept the same. Then return the number of unique elements in `nums`.

* Only the first `k` elements of `nums` are checked by the judge.
* Remaining elements beyond index `k - 1` do not matter.

### Examples
* **Input:** `nums = [1, 1, 2]`  
  **Output:** `2, nums = [1, 2, _]`
* **Input:** `nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]`  
  **Output:** `5, nums = [0, 1, 2, 3, 4, _, _, _, _, _]`

---

## Approach: Two Pointers
Since the input array is already sorted, all duplicate elements are adjacent to one another. We can solve this optimally in a single pass using two pointers:
1. **Write Pointer (`k`):** Tracks the position where the next unique element should be written. Starts at `1` since `nums[0]` is always unique.
2. **Read Pointer (`i`):** Scans through the array from index `1` to `nums.length - 1`.
3. Whenever `nums[i] != nums[i - 1]`, we have encountered a new unique element. We copy `nums[i]` to `nums[k]` and increment `k`.

---

## Complexity Analysis
* **Time Complexity:** $\mathcal{O}(n)$ — We traverse the array of length $n$ once.
* **Space Complexity:** $\mathcal{O}(1)$ — All modifications are done in-place without allocating extra memory.

---

