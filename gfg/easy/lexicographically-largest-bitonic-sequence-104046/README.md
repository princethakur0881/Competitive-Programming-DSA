# Lexicographically Largest Bitonic Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given three integers **n**, **l** and **r**, construct the lexicographically largest bitonic sequence of length **n** such that every element lies within the range [l, r] (inclusive).

- A bitonic sequence is a sequence that first strictly increases and then strictly decreases, with exactly one peak element.
- Both the strictly increasing and strictly decreasing parts must contain at least two elements each, including the common peak element.

If no such sequence can be constructed, return [-1].

 **Examples:** 

```
Input: n = 5, l = 3, r = 10
Output: [9, 10, 9, 8, 7]
Explanation: The sequence strictly increases from 9 to 10 and then strictly decreases from 10 to 7. It is the lexicographically largest valid bitonic sequence of length 5 within the given range.
``` ```
Input: n = 7, l = 2, r = 5
Output: [2, 3, 4, 5, 4, 3, 2]
Explanation: The sequence strictly increases from 2 to 5 and then strictly decreases from 5 to 2.
``` ```
Input: n = 6, l = 1, r = 3
Output: [-1]
Explanation: The maximum possible length of a bitonic sequence is 5. Therefore, constructing a sequence of length 6 is not possible.
```

## Solution

**Language:** Java  
**Runtime:** 1.21 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T14:53:27.604Z  

```java
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
     int range = r - l + 1;

          // Check whether construction is possible
          if (n > 2 * range - 1) {
              return new int[]{-1};
          }

          // Minimum increasing part required
          int peakIndex = Math.max(1, n - range);

          int[] ans = new int[n];

          // Strictly increasing part
          for (int i = 0; i <= peakIndex; i++) {
              ans[i] = r - peakIndex + i;
          }

          // Strictly decreasing part
          for (int i = 1; i < n - peakIndex; i++) {
              ans[peakIndex + i] = r - i;
          }

          return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1)