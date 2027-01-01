# Split into Sorted Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an **arr** [] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.

 **Examples:** 

```
Input: arr[] = [3, 5, 1, 2]
Output: 2
Explanation: We partition the array into two strictly decreasing subsequences: [3, 1] and [5, 2].

``` ```
Input: arr[] = [3, 3, 3]
Output: 3
Explanation: Since the subsequences must be strictly decreasing, no two equal elements can belong to the same subsequence. Therefore, three subsequences are required: [3], [3] and [3].

```

## Solution

**Language:** Java  
**Runtime:** 0.76 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T16:59:35.474Z  

```java
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
       ArrayList<Integer> tails = new ArrayList<>();

               for (int num : arr) {

                   int left = 0;
                   int right = tails.size();

                   while (left < right) {

                       int mid = left + (right - left) / 2;

                       if (tails.get(mid) > num) {
                           right = mid;
                       } 
                       else {
                           left = mid + 1;
                       }
                   }

                   if (left == tails.size()) {
                       tails.add(num);
                   } 
                   else {
                       tails.set(left, num);
                   }
               }

               return tails.size();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-into-subsequences/1)