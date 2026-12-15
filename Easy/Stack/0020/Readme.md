# 20. Valid Parentheses

**Difficulty:** Easy  
**Topics:** String, Stack  

---

## 📝 Problem Statement

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:
1. Open brackets must be closed by the same type of brackets.
2. Open brackets must be closed in the correct order.
3. Every close bracket has a corresponding open bracket of the same type.

---

## 💡 Examples

### Example 1:
* **Input:** `s = "()"`
* **Output:** `true`

### Example 2:
* **Input:** `s = "()[]{}"`
* **Output:** `true`

### Example 3:
* **Input:** `s = "(]"`
* **Output:** `false`

### Example 4:
* **Input:** `s = "([])"`
* **Output:** `true`

### Example 5:
* **Input:** `s = "([)]"`
* **Output:** `false`

---

## 🔒 Constraints

* `1 <= s.length <= 10^4`
* `s` consists of parentheses only `'()[]{}'`.

---

## 🚀 Approach & Intuition

To ensure brackets are closed in the **Last-In, First-Out (LIFO)** order, a **Stack** is the ideal data structure:

1. **Traverse the string** character by character.
2. **Push Opening Brackets:** Whenever an opening bracket (`(`, `{`, `[`) is encountered, push it onto the stack.
3. **Validate Closing Brackets:** When a closing bracket (`)`, `}`, `]`) appears:
   * Check if the stack is empty. If it is, there is no matching opening bracket, so the string is invalid.
   * Pop the top element from the stack and verify that it matches the current closing bracket's type. If it does not match, the string is invalid.
4. **Final Check:** After processing all characters, the stack must be completely empty. If any unclosed opening brackets remain, the string is invalid.

---

## 📊 Complexity Analysis

* **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the length of the string `s`. We traverse the string once, and each stack `push` and `pop` operation takes $\mathcal{O}(1)$ time.
* **Space Complexity:** $\mathcal{O}(n)$ in the worst case (e.g., `"(((([["`), where all characters are opening brackets and get pushed onto the stack.
