# Implement Queue using Stacks (LeetCode 232)

A Java implementation of a First-In, First-Out (FIFO) Queue using two Last-In, First-Out (LIFO) Stacks.

## Approach
This solution prioritizes `O(1)` retrieval (`pop` and `peek`) by making the `push` operation costly:
1. Move all existing elements from the primary stack (`s1`) to a temporary stack (`s2`).
2. Push the new element onto the bottom of `s1`.
3. Move all elements back from `s2` to `s1` so the oldest element remains on top.

## Complexity Analysis
* **Time Complexity:**
  * `push(x)`: $O(n)$ — Transfers all elements between stacks twice.
  * `pop()`: $O(1)$ — Directly pops from `s1`.
  * `peek()`: $O(1)$ — Directly peeks at `s1`.
  * `empty()`: $O(1)$ — Checks if `s1` is empty.
* **Space Complexity:** $O(n)$ — Stores $n$ elements across the two stacks.


