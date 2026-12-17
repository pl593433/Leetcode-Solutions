# Longest Common Prefix (Java)

This repository contains an optimized Java solution for the **Longest Common Prefix** problem (LeetCode #14) using the Horizontal Scanning approach.

## 📝 Problem Statement
Write a function to find the longest common prefix string amongst an array of strings (`strs`). If there is no common prefix, return an empty string `""`.

### Examples
* **Input:** `strs = ["flower", "flow", "flight"]`  
  **Output:** `"fl"`
* **Input:** `strs = ["dog", "racecar", "car"]`  
  **Output:** `""` *(Explanation: There is no common prefix among the input strings.)*

---

## 💡 Approach: Horizontal Scanning
1. **Initial Assumption:** Assume the first string in the array (`strs[0]`) is the common prefix (`pri`).
2. **Iterative Trimming:** Loop through the remaining strings in the array. While the current string does not start with `pri` (`indexOf(pri) != 0`), shorten `pri` by removing one character from the end.
3. **Early Exit:** If `pri` becomes empty at any point, return `""` immediately.

---

## ⏱️ Complexity Analysis
* **Time Complexity:** $O(S)$ — where $S$ is the sum of all characters in all strings. In the worst case, every character is compared once.
* **Space Complexity:** $O(1)$ — no extra space or additional data structures are used.

---

## 🚀 How to Run

1. Clone the repository or download the `Main.java` file.
2. Open your terminal or command prompt and run the following commands:

```bash
javac Main.java
java Main
```
