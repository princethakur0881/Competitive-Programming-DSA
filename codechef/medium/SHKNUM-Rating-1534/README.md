# SHKNUM - Rating 1534

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Sheokand and Number

Sheokand is good at mathematics. One day, to test his math skills, Kaali gave him an integer $N$. To impress Kaali, Sheokand has to convert $N$ into an integer $M$ that can be represented in the form $2^x + 2^y$ (where $x$ and $y$ are non-negative integers such that $x \neq y$). In order to do that, he can perform two types of operations:

- add $1$ to $N$
- subtract $1$ from $N$

However, Sheokand is preparing for his exams. Can you help him find the minimum number of operations required to convert $N$ into a valid integer $M$?

### Input
- The first line of the input contains a single integer $T$ denoting the number of test cases. The description of $T$ test cases follows.
- The first and only line of each testcase contains a single integer $N$.
### Output

For each test case, print a single line containing one integer — the minimum required number of operations.

### Constraints
- $1 \le T \le 100,000$
- $1 \le N \le 10^9$
### Subtasks

 **Subtask #1 (30 points):** $1 \le T \le 1,000$

 **Subtask #2 (70 points):** original constraints

### Sample 1:
Input
Output
```
3
10
22
4
```
```
0
2
1
```
### Explanation:

 **Example case 1:** $N=10$ is already in the form $2^x + 2^y$, with $x=3$ and $y=1$.

 **Example case 2:** $N=22$ can be converted into $M=20=2^2+2^4$ or $M=24=2^3+2^4$ in two operations.

 **Example case 3:** $N=4$ can be converted into $M=3=2^0+2^1$ or $M=5=2^0+2^2$ in one operation.

## Solution

**Language:** Java  
**Runtime:** 0.65 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:04:31.669Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
 static List<Long> good = new ArrayList<>();

    // Method to initialize the 'good' list with valid numbers
    static void init() {
        for (int i = 0; i <= 30; ++i) {
            for (int j = i + 1; j <= 30; ++j) {
                long x = (1L << i) + (1L << j); // Shift and add bits
                if (x <= 2000000000) {
                    good.add(x);
                }
            }
        }
    }

    // Method to get the absolute value of an integer
    static int absi(int x) {
        return (x < 0 ? -x : x);
    }

    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        init(); // Initialize the 'good' list
        int t = Integer.parseInt(br.readLine()); // Read number of test cases

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine()); // Read input number
            int ans = Integer.MAX_VALUE;

            for (long value : good) {
                ans = Math.min(ans, absi((int) (value - n)));
            }

            System.out.println(ans);
	}
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SHKNUM)