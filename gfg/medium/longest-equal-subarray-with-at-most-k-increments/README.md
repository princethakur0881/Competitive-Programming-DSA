# Longest Equal Subarray with K Increments

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of positive integers and an integer **k**, find the maximum length of a contiguous subarray whose elements can be made equal using **at most k** increments.

- In one operation, you can increment any element of the array by 1.
- An element can be incremented multiple times, but the total number of operations must not exceed k.

 **Note:** You can only increase the elements, not decrease them.

 **Examples:** 

```
Input: arr[] = [2, 4, 8, 5, 9, 6], k = 6
Output: 3
Explanation: The subarray [8, 5, 9] can be converted into [9, 9, 9] using 5 increments. Hence, the maximum possible length is 3.
``` ```
Input: arr[] = [2, 2, 4], k = 10
Output: 3
Explanation: The entire array can be converted into [4, 4, 4] using 4 increments.
``` ```
Input: arr[] = [1, 2, 3, 4], k = 2
Output: 2
Explanation: The subarray [1, 2] can be converted into [2, 2] using 1 increment. No subarray of length 3 can be made equal within 2 increments.
```

## Solution

**Language:** Java  
**Runtime:** 0.43 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T14:48:23.847Z  

```java
class Solution {
    public int longestEqualK(int[] arr, int k) {
     int n = arr.length;

        long sum = 0;

        int l = 0, ans = 0;



        int[] dq = new int[n];

        int head = 0, tail = 0; // head is inclusive, tail is exclusive



        for (int r = 0; r < n; r++) {

            sum += arr[r];



            // Pop smaller or equal elements from the back

            while (head < tail && arr[dq[tail - 1]] <= arr[r]) {

                tail--;

            }

            dq[tail++] = r;



            // Shrink window from the left if cost exceeds k

            while (sum > 0 && (long) arr[dq[head]] * (r - l + 1) - sum > k) {

                sum -= arr[l];

                if (dq[head] == l) {

                    head++;

                }

                l++;

            }



            ans = Math.max(ans, r - l + 1);

        }



        return ans;


    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1)