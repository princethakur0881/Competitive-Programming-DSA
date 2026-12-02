# DOOMSHIFT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### For I am Doom

 *"For I am Doom. And even Doom requires processing power."* 

Doctor Doom's mainframe works with $N$-bit integers ($0 \leq x \lt 2^N$).
To decrypt a signal $x$ with a key $K$, it computes

$$ f(x) = \left((x \cdot 2^K) \bmod 2^N \right) \oplus \left\lfloor x / 2^K \right\rfloor, $$

that is, the XOR of $x$ shifted left by $K$ bits (keeping only the lowest $N$ bits) and $x$ shifted right by $K$ bits.

Given $N$, $K$, a limit $M$ and a target $Y$, count the integers $x$ with $0 \leq x \leq M$ such that $f(x) = Y$.
$M$ and $Y$ are given as binary strings of length $N$.

Since the answer can be large, output it modulo $998\,244\,353$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of three lines of input. The first line of each test case contains two space-separated integers $N$ and $K$. The second line contains a binary string of length $N$ — the integer $M$, most significant bit first. The third line contains a binary string of length $N$ — the integer $Y$, most significant bit first.
### Output Format

For each test case, output on a new line the number of integers $x$ with $0 \leq x \leq M$ and $f(x) = Y$, modulo $998\,244\,353$.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq K \lt N$
- The two strings consist of the characters 0 and 1 and have length exactly $N$.
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
4 1
1011
0010
5 2
11010
10001
8 3
10101111
00110100
6 1
100101
110000

```

```
1
2
3
0

```

### Explanation:

 **Test case 1:**  The only value $x \leq M$ with $f(x) = Y$ is `0001`: shifting it left by $1$ gives `0010` and shifting it right by $1$ gives `0000`, so $f(x) =$ `0010` $= Y$.

 **Test case 2:**  The values $x \leq M$ with $f(x) = Y$ are `00100` and `10101`.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T16:15:56.373Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DOOMSHIFT)