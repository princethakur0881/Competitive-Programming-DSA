# Largest Permutation with Corner Insertions

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of positive integers, construct a result array with the lexicographically largest possible permutation and the following conditions.

- Result array is initially empty.
- Process the elements of arr[] from left to right.
- For each processed element of arr[], insert it either at the beginning or at the end of the result array.

 **Examples:** 

```
Input: arr[] = [3, 1, 2, 4]
Output: [4, 3, 1, 2]
Explanation: Insert 3 into the empty array. Append 1 and 2 at the end, then insert 4 at the beginning to obtain the lexicographically largest permutation.

``` ```
Input: arr[] = [2, 5, 1, 7, 3]
Output: [7, 5, 2, 1, 3]
Explanation: Insert 2 at the beginning, followed by 5 and 7 at the beginning. Append 1 and 3 at the end to obtain the lexicographically largest permutation.

``` ```
Input: arr[] = [1, 2, 3, 4]
Output: [4, 3, 2, 1]
Explanation: Insert each element at the beginning to obtain the lexicographically largest permutation.
```

## Solution

**Language:** Java  
**Runtime:** 0.92 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T15:25:05.658Z  

```java
class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
    int n = arr.length;

         ArrayList<Integer> ans = new ArrayList<>(n);

         if (n == 0) return ans;



         boolean[] toFront = new boolean[n];

         int currentMax = arr[0];

         toFront[0] = true;



         // 1. Mark elements that would be pushed to the front

         for (int i = 1; i < n; i++) {

             if (arr[i] >= currentMax) {

                 currentMax = arr[i];

                 toFront[i] = true;

             }

         }



         // 2. Add front-marked elements in reverse order (simulates addFirst)

         for (int i = n - 1; i >= 0; i--) {

             if (toFront[i]) {

                 ans.add(arr[i]);

             }

         }



         // 3. Add remaining elements in original order (simulates addLast)

         for (int i = 0; i < n; i++) {

             if (!toFront[i]) {

                 ans.add(arr[i]);

             }

         }



         return ans;



    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lexicographically-largest-permutation/1)