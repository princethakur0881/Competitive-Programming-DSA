# Find Right Interval

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array of `intervals`, where `intervals[i] = [starti, endi]` and each `starti` is  **unique**.

The  **right interval**  for an interval `i` is an interval `j` such that `startj >= endi` and `startj` is  **minimized**. Note that `i` may equal `j`.

Return  *an array of  **right interval**  indices for each interval `i`*. If no  **right interval**  exists for interval `i`, then put `-1` at index `i`.

 

Original
Java
 **Example 1:** 

```
Input: intervals = [[1,2]]
Output: [-1]
Explanation: There is only one interval in the collection, so it outputs -1.

```

 **Example 2:** 

```
Input: intervals = [[3,4],[2,3],[1,2]]
Output: [-1,0,1]
Explanation: There is no right interval for [3,4].
The right interval for [2,3] is [3,4] since start0 = 3 is the smallest start that is >= end1 = 3.
The right interval for [1,2] is [2,3] since start1 = 2 is the smallest start that is >= end2 = 2.

```

 **Example 3:** 

```
Input: intervals = [[1,4],[2,3],[3,4]]
Output: [-1,2,-1]
Explanation: There is no right interval for [1,4] and [3,4].
The right interval for [2,3] is [3,4] since start2 = 3 is the smallest start that is >= end1 = 3.

```

 

 **Constraints:** 

- 1 <= intervals.length <= 2 * 104
- intervals[i].length == 2
- -106 <= starti <= endi <= 106
- The start point of each interval is unique.

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 50.97%)  
**Memory:** 48.9 MB (beats 94.56%)  
**Submitted:** 2026-12-07T17:35:04.873Z  

```java
class Solution {
    public int[] findRightInterval(int[][] intervals) {
           HashMap<Integer, Integer> map = new HashMap<>();
        int m = intervals.length;
        int n = intervals[0].length;
        int[] sp = new int[m];                  //array of starting points
        
        for(int i = 0; i < m; i++) {
            sp[i] = intervals[i][0];            
            map.put(sp[i], i);                  //(key=start_point, val=index)
        }
        
        Arrays.sort(sp);                        //sort array of starting points
        int[] result = new int[m];
        
        for(int i = 0; i < m; i++) {
            int l = 0, r = m - 1;
            boolean found = false;              //to see if result was found
            int min = -1;
            int ep = intervals[i][n - 1];       //ep = endpoint
            while(l <= r) {                     //binarySearch on arr of start points
                int mid = (l + ((r - l) / 2));
                if(sp[mid] >= ep) {
                    min = sp[mid];              
                    found = true;               
                    r = mid - 1;
                }
                else {
                    l = mid + 1;
                }
            }
            result[i] = found ? map.get(min) : -1;
        }
        return result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-right-interval/)