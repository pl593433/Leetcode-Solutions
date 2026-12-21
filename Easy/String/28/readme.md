# 28. Find the Index of the First Occurrence in a String

**Difficulty:** Easy  
**Language:** Java  


## Problem Statement
Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

## Approach
This solution utilizes Java's built-in `String.indexOf()` method to find the starting index of the first occurrence of the target substring.

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(N \times M)$ in the worst case, where $N$ is the length of `haystack` and $M$ is the length of `needle`.
- **Space Complexity:** $\mathcal{O}(1)$ as no auxiliary data structures are used.
