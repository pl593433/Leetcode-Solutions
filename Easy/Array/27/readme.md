# LeetCode 27: Remove Element (Java)

questions is to remove all occurrences of `val` from an integer array `nums` in-place and return the count `k` of remaining elements.

## Files Included

| File | Approach | Time Complexity | Space Complexity |
| :--- | :--- | :---: | :---: |
| `removeelement1.java` | Brute Force (Extra Array) | $O(n)$ | $O(n)$ |
| `removeelement2.java` | Optimal (In-Place Two-Pointer) | $O(n)$ | $O(1)$ |

---

## 1. `removeelement1.java` — Brute Force Approach

### How It Works
1. **Count valid elements:** Loops through `nums` to count how many elements are not equal to `val`.
2. **Allocate & fill helper array:** Creates `expectednums` of size `count` and copies all elements `!= val` into it.
3. **Copy back to `nums`:** Overwrites the first `count` positions of `nums` with `expectednums` and returns `count`.

### Complexity
- **Time:** $O(n)$ — makes three linear passes over the array.
- **Space:** $O(n)$ — allocates an extra array `expectednums` of size up to $n$.

---

## 2. `removeelement2.java` — Optimal Two-Pointer Approach

### How It Works
1. Uses a slow pointer `count` to track where the next valid element should be placed.
2. Iterates through `nums` with fast pointer `i`; whenever `nums[i] != val`, writes `nums[i]` to `nums[count]` and increments `count`.
3. Returns `count` once the loop finishes—no extra array needed.

### Complexity
- **Time:** $O(n)$ — completes in a single pass.
- **Space:** $O(1)$ — modifies `nums` directly in-place with constant extra memory.

---

## How to Run Locally

Compile and run either file from the terminal:

```bash
# Run brute-force version
javac removeelement1.java
java Solution

# Run optimal version
javac removeelement2.java
java Solution
