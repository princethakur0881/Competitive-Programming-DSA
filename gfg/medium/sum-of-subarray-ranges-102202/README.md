# Sum of Subarray Ranges

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]**, find the sum of the ranges of all possible non-empty subarrays.

The range of a subarray is defined as the difference between its maximum and minimum elements (i.e., maximum - minimum).

 **Note:** The sum of all subarray ranges is guaranteed to fit in a 32-bit signed integer.

 **Examples:** 

```
Input: arr[] = [1, 2, 3]
Output: 4
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[1] -> 1 - 1 = 0
[2] -> 2 - 2 = 0
[3] -> 3 - 3 = 0
[1, 2] -> 2 - 1 = 1
[2, 3] -> 3 - 2 = 1
[1, 2, 3] -> 3 - 1 = 2 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
``` ```
Input: arr[] = [-32, 0, -2, 72]
Output: 318
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[-32] -> -32 - (-32) = 0
[0] -> 0 - 0 = 0 [-2] -> -2 - (-2) = 0 [72] -> 72 - 72 = 0 [-32, 0] -> 0 - (-32) = 32 [0, -2] -> 0 - (-2) = 2 [-2, 72] -> 72 - (-2) = 74 [-32, 0, -2] -> 0 - (-32) = 32 [0, -2, 72] -> 72 - (-2) = 74 [-32, 0, -2, 72] -> 72 - (-32) = 104 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 0 + 32 + 2 + 74 + 32 + 74 + 104 = 318.
```

## Solution

**Language:** Java  
**Runtime:** 0.32 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T16:12:08.951Z  

```java
class Solution {
    public int subarrayRanges(int[] arr) {
       int n = arr.length;

           int[] stack = new int[n];

           long maxSum = sumSubarrayExtremes(arr, n, stack, true);

           long minSum = sumSubarrayExtremes(arr, n, stack, false);

           return (int) (maxSum - minSum);

       }



       private long sumSubarrayExtremes(int[] arr, int n, int[] stack, boolean isMax) {

           long total = 0;

           int top = -1;



           for (int i = 0; i <= n; i++) {

               while (top != -1 && (i == n || (isMax ? arr[stack[top]] <= arr[i] : arr[stack[top]] >= arr[i]))) {

                   int mid = stack[top--];

                   int left = mid - (top == -1 ? -1 : stack[top]);

                   int right = i - mid;

                   total += (long) arr[mid] * left * right;

               }

               if (i < n) {

                   stack[++top] = i;

               }

           }



           return total;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1)