# Peak Index in a Mountain Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer **mountain** array `arr` of length `n` where the values increase to a **peak element** and then decrease.

Return the index of the peak element.

Your task is to solve it in `O(log(n))` time complexity.

 

Original
Java
 **Example 1:** 

 **Input:** arr = [0,1,0]

 **Output:** 1

 **Example 2:** 

 **Input:** arr = [0,2,1,0]

 **Output:** 1

 **Example 3:** 

 **Input:** arr = [0,10,5,2]

 **Output:** 1

 

 **Constraints:** 

- `3 <= arr.length <= 105`
- `0 <= arr[i] <= 106`
- `arr` is **guaranteed** to be a mountain array.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 79.6 MB (beats 67.37%)  
**Submitted:** 2026-12-22T17:42:25.176Z  

```java
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int l = 0, r = arr.length - 1, m;
        while (l < r) {
            m = l+(r-l) / 2;
            if (arr[m] < arr[m + 1])
                l = m + 1;
            else
                r = m;
        }
        return l;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/peak-index-in-a-mountain-array/)