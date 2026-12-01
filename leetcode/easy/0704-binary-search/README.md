# Binary Search

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with `O(log n)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4

```

 **Example 2:** 

```
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in nums so return -1

```

 

 **Constraints:** 

- 1 <= nums.length <= 104
- -104 < nums[i], target < 104
- All the integers in nums are unique.
- nums is sorted in ascending order.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 48 MB (beats 38.71%)  
**Submitted:** 2026-12-01T10:29:09.227Z  

```java
class Solution {
    static int binarySearch(int []arr,int target,int low,int high){
        if(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target)return mid;
            else if(arr[mid]<=target) return binarySearch(arr,target,mid+1,high);
            else return binarySearch(arr,target,low, mid-1);
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        return binarySearch(nums,target,0,nums.length-1);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/binary-search/)