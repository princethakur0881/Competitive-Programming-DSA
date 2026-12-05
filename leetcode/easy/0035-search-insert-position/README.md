# Search Insert Position

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with `O(log n)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,3,5,6], target = 5
Output: 2

```

 **Example 2:** 

```
Input: nums = [1,3,5,6], target = 2
Output: 1

```

 **Example 3:** 

```
Input: nums = [1,3,5,6], target = 7
Output: 4

```

 

 **Constraints:** 

- 1 <= nums.length <= 104
- -104 <= nums[i] <= 104
- nums contains distinct values sorted in ascending order.
- -104 <= target <= 104

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 44 MB (beats 84.09%)  
**Submitted:** 2026-12-05T18:40:18.820Z  

```java
class Solution {
    static int binarySearch(int nums[],int target,int left,int right){
        if(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid] <target)  return binarySearch(nums,target,mid+1,right);
            else if(nums[mid]>target)  return binarySearch(nums,target,left,mid-1);
            else {
                return mid;
            }
            
        }
        return left;
    }
    public int searchInsert(int[] nums, int target) {
         return  binarySearch(nums,target,0,nums.length-1);
      
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-insert-position/)