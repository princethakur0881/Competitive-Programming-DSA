# Min and Max in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, find the minimum and maximum elements in the array.

 **Examples:** 

```
Input: arr[] = [1, 4, 3, 5, 8, 6]
Output: [1, 8]
Explanation: Minimum is 1 and maximum is 8
``` ```
Input: arr[] = [5, 5, 5, 5]
Output: [5, 5]
Explanation: Both min and max are 5.
``` ```
Input: arr[] = [10]
Output: [10, 10]
Explanation: Since there is single element, both min and max are same.
```

## Solution

**Language:** Python  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T13:06:31.735Z  

```py
class Solution:
    def getMinMax(self, arr: list[int]) -> tuple[int, int]:
        # return(min(arr),max(arr))
        min =arr[0]
        max = arr[0]
        for i in arr:
            if i<min:
                min=i
            elif i>max:
                max =i
        return (min,max)
        
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1)