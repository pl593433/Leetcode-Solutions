# 58. Length of Last Word

**Difficulty:** Easy  
**Topic:** String  
**Language:** Java  

## Problem Statement
Given a string `s` consisting of words and spaces, return the length of the last word in the string. A word is a maximal substring consisting of non-space characters only.

### Examples
* **Input:** `s = "Hello World"` → **Output:** `5`
* **Input:** `s = "   fly me   to   the moon  "` → **Output:** `4`
* **Input:** `s = "luffy is still joyboy"` → **Output:** `6`

## Approach & Intuition
Instead of trimming the entire string or splitting it into an array (which takes extra memory), we can traverse the string backward from the last index:
1. **Skip trailing spaces:** Move a pointer `i` backward from `s.length() - 1` while `s.charAt(i) == ' '`.
2. **Count the last word:** Continue moving `i` backward and incrementing `length` until a space is encountered or `i < 0`.

## Complexity Analysis
* **Time Complexity:** $\mathcal{O}(n)$, where $n$ is the length of the string. In the worst case (a single word with no spaces), we traverse the entire string once.
* **Space Complexity:** $\mathcal{O}(1)$, since only two integer variables (`length` and `i`) are used.


