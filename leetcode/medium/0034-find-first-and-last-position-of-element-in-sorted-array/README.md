# Find First and Last Position of Element in Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` sorted in non-decreasing order, find the starting and ending position of a given `target` value.

If `target` is not found in the array, return `[-1, -1]`.

You must write an algorithm with `O(log n)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: nums = [5,7,7,8,8,10], target = 8
Output: [3,4]

```

 **Example 2:** 

```
Input: nums = [5,7,7,8,8,10], target = 6
Output: [-1,-1]

```

 **Example 3:** 

```
Input: nums = [], target = 0
Output: [-1,-1]

```

 

 **Constraints:** 

- 0 <= nums.length <= 105
- -109 <= nums[i] <= 109
- nums is a non-decreasing array.
- -109 <= target <= 109

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42.5 MB  
**Submitted:** 2026-12-06T11:11:15.317Z  

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length==0)return new int[]{-1,-1};
        if(nums.length==1) return new int []{0,-1};
        int n = nums.length;
        int left = 0;
        int right = n-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                return new int[]{mid-1,mid};
            }
            else if(nums[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
            
        }
        return new int[]{-1,-1};
    }
    //     return new int[] {findFirst(nums, target), findLast(nums, target)};
    // }

    // private int findFirst(int[] nums, int target) {
    //     int left = 0, right = nums.length - 1;
    //     int ans = -1;

    //     while (left <= right) {
    //         int mid = left + (right - left) / 2;

    //         if (nums[mid] == target) {
    //             ans = mid;
    //             right = mid - 1; // search left half
    //         } else if (nums[mid] < target) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }

    //     return ans;
    // }

    // private int findLast(int[] nums, int target) {
    //     int left = 0, right = nums.length - 1;
    //     int ans = -1;

    //     while (left <= right) {
    //         int mid = left + (right - left) / 2;

    //         if (nums[mid] == target) {
    //             ans = mid;
    //             left = mid + 1; // search right half
    //         } else if (nums[mid] < target) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }

    //     return ans;
    // }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)