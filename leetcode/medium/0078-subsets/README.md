# Subsets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` of  **unique**  elements, return  *all possible*   *subsets*   *(the power set)*.

The solution set  **must not**  contain duplicate subsets. Return the solution in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [[],[0]]

```

 

 **Constraints:** 

- 1 <= nums.length <= 10
- -10 <= nums[i] <= 10
- All the numbers of nums are unique.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 95.67%)  
**Memory:** 44.1 MB (beats 25.13%)  
**Submitted:** 2026-12-01T11:43:30.872Z  

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
     List<List<Integer>> res = new ArrayList<>();
     List<Integer>subset = new ArrayList<>();
     createSubset(nums,0,res,subset);
      return res;
        
    }
    private void createSubset(int nums[],int i, List<List<Integer>> res, List<Integer> subset){
        if(i==nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }
        //include 
        subset.add(nums[i]);
        createSubset(nums,i+1,res,subset);

        //exclude
        subset.remove(subset.size()-1);
        createSubset(nums,i+1,res,subset);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsets/)