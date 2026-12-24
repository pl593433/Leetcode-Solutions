# Single Number (LeetCode #136)

## 📝 Problem Statement
Given a non-empty array of integers `nums`, every element appears **twice** except for one. Find and return that single unique element.

**Requirements:**
* **Time Complexity:** Linear runtime ($O(n)$)
* **Space Complexity:** Constant extra space ($O(1)$)

---

## 💡 Approach: Bitwise XOR
To avoid using extra memory (like a HashMap or HashSet), this solution uses the **Bitwise XOR (`^`)** operator. It works based on two fundamental properties of XOR:

1. **Self-Inverse ($a \oplus a = 0$):** XORing any number with itself cancels it out to zero.
2. **Identity ($a \oplus 0 = a$):** XORing any number with zero leaves the number unchanged.

Because XOR is both commutative and associative, the order of elements does not matter. As we traverse the array, all duplicate pairs cancel each other out, leaving only the single unique number.

---

## 🔍 Dry Run Example
**Input:** `nums = [4, 1, 2, 1, 2]`

| Step | Current Element | Operation | Running Result |
| :--- | :---: | :---: | :---: |
| Start | - | - | `0` |
| 1 | `4` | `0 ^ 4` | `4` |
| 2 | `1` | `4 ^ 1` | `5` |
| 3 | `2` | `5 ^ 2` | `7` |
| 4 | `1` | `7 ^ 1` | `6` |
| 5 | `2` | `6 ^ 2` | **`4`** |

**Final Output:** `4`

---

## 📊 Complexity Analysis
* **Time Complexity:** $O(n)$ — The array is traversed only once.
* **Space Complexity:** $O(1)$ — No extra data structures are used; only a single variable stores the result.
