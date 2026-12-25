# Implement Stack using Queues (Java)

A clean Java implementation of a Last-In-First-Out (LIFO) stack using two First-In-First-Out (FIFO) queues (`java.util.Queue` and `java.util.LinkedList`).

## How It Works
- **`push(int x)`**: Adds the new element to `Queue2`, transfers all existing elements from `Queue1` into `Queue2`, and swaps the two queue references. This keeps the newest element at the front of `Queue1`.
- **`pop()`**: Removes and returns the front element of `Queue1`.
- **`top()`**: Returns the front element of `Queue1` without removing it.
- **`empty()`**: Checks whether `Queue1` contains any elements.

## Time & Space Complexity

| Operation | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| `push(int x)` | O(n) | O(1) auxiliary |
| `pop()` | O(1) | O(1) |
| `top()` | O(1) | O(1) |
| `empty()` | O(1) | O(1) |

*Note: Overall space complexity to store `n` elements is **O(n)**.*

