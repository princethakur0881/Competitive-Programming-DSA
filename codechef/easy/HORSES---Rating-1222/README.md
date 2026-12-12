# HORSES - Rating 1222

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:52:32.360Z  

```py
t = int(input())
for _ in range(t):
    n, k = map(int, input().split())
    a = list(map(int, input().split()))
    # your code goes here
    a.sort()
    
    sum_val = sum(a[k:n-k])
    average = sum_val / (n - 2 * k)
    
    print(f"{average:.6f}")
```

---

[View on CodeChef](https://www.codechef.com/problems/HORSES)