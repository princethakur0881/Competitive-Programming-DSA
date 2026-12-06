# Trapping Rain Water

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an array  **arr[]** with non-negative integers representing the height of blocks. If the width of each block is 1, compute how much water can be trapped between the blocks during the rainy season. 

 **Examples:** 

```
Input: arr[] = [3, 0, 1, 0, 4, 0, 2]
Output: 10
Explanation: Total water trapped = 0 + 3 + 2 + 3 + 0 + 2 + 0 = 10 units.

```

```
Input: arr[] = [3, 0, 2, 0, 4]
Output: 7
Explanation: Total water trapped = 0 + 3 + 1 + 3 + 0 = 7 units.

```

```
Input: arr[] = [1, 2, 3, 4]
Output: 0
Explanation: We cannot trap water as there is no height bound on both sides.
```

```
Input: arr[] = [2, 1, 5, 3, 1, 0, 4]
Output: 9
Explanation: Total water trapped = 0 + 1 + 0 + 1 + 3 + 4 + 0 = 9 units.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T11:38:41.038Z  

```java
class Solution {
    public int maxWater(int arr[]) {
    int n =arr.length;
           int l =0;
           int r =n-1;
           int lMax = 0,rMax =0;
           int totalWater =0;
           while(l<r){
   if(arr[l]<arr[r]){
       if(arr[l]>=lMax){
           lMax = arr[l];
       }else{
           totalWater += lMax -arr[l];

       }
       l++;
   }
   else{
       if(arr[r]>=rMax){
           rMax = arr[r];
       }
       else{
           totalWater += rMax-arr[r];
       }
       r--;
   }

           }
   return totalWater;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/trapping-rain-water-1587115621/1)