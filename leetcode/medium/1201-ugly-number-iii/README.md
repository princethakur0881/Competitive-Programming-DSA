# Ugly Number III

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An  **ugly number**  is a positive integer that is divisible by `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `nth`  **ugly number**.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, a = 2, b = 3, c = 5
Output: 4
Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.

```

 **Example 2:** 

```
Input: n = 4, a = 2, b = 3, c = 4
Output: 6
Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4th is 6.

```

 **Example 3:** 

```
Input: n = 5, a = 2, b = 11, c = 13
Output: 10
Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5th is 10.

```

 

 **Constraints:** 

- 1 <= n, a, b, c <= 109
- 1 <= a  *b*  c <= 1018
- It is guaranteed that the result will be in range [1, 2 * 109].

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 1.38%)  
**Memory:** 42.1 MB (beats 8.72%)  
**Submitted:** 2026-12-01T17:52:36.181Z  

```java
import java.math.BigInteger;
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c), abc = lcm(ab, c);
        LongUnaryOperator count = x -> x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;  // ugly numbers up to x

        long x = BigInteger.valueOf(n).multiply(BigInteger.valueOf(abc))  // n * abc does not fit in long
                .divide(BigInteger.valueOf(count.applyAsLong(abc))).longValue();  // every abc numbers hold count(abc) ugly ones, evenly enough
        x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));  // the last ugly number up to x
        long have = count.applyAsLong(x);
        while (have < n) {  // too few: step to the next ugly number
            x = Math.min(x - x % a + a, Math.min(x - x % b + b, x - x % c + c));
            have++;
        }
        while (have > n) {  // too many: step back to the previous one
            x--;
            x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));
            have--;
        }
        return (int) x;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y; 
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/ugly-number-iii/)