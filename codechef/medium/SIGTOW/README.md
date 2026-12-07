# SIGTOW

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Signal Towers

There are $N$ positions in a row, numbered from $1$ to $N$. Each position contains either a  **signal tower**  or a barrier. You are given an array $A$: if $A_i = 0$, position $i$ has a signal tower, and if $A_i > 0$, it has a barrier of strength $A_i$.

Initially, every tower has  **signal strength**  $0$. At the end of each second, the strength of every tower increases by $P$. Signals then spread instantly. Time is measured in whole seconds, so after $t$ seconds the strength of every tower is $t \cdot P$.

A tower's signal travels to the left and to the right. A signal can pass through a barrier if its strength is at least the strength of the barrier. A barrier that is too strong for the signal stops it from going any farther in that direction. Towers never block signals.

A signal from a tower reaches a barrier at position $i$ if every barrier between the tower and position $i$, and the barrier at position $i$ itself, has strength at most the signal's strength.

For each barrier, find the  **earliest non-negative integer time**  $t$ at which some tower's signal reaches it.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- The first line of each test case contains two space-separated integers $N$ and $P$.
- The second line of each test case contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format

For each test case, print $N$ space-separated integers on a single line. The $i$-th integer is the earliest time at which a signal reaches the barrier at position $i$, or $0$ if position $i$ contains a tower.

### Constraints
- $1 \le T \le 10^5$
- $1 \le N \le 3 \times 10^5$
- $1 \le P \le 10^9$
- $0 \le A_i \le 10^9$
- At least one $A_i$ is $0$.
- The sum of $N$ over all test cases does not exceed $3 \times 10^5$.
### Sample 1:
Input
Output

```
3
5 2
0 5 1 3 2
7 3
3 0 8 2 4 0 7
1 5
0
```

```
0 3 3 3 3
1 0 3 2 2 0 3
0
```

### Explanation:

 **Test case 1:**  The only tower is at position $1$, and the strength after $1$, $2$ and $3$ seconds is $2$, $4$ and $6$. Every signal must first pass the barrier of strength $5$ at position $2$. The strength reaches at least $5$ after $3$ seconds, when it is $6$. At that moment, the signal also passes all the remaining barriers, since they have strength at most $5$. So every barrier is reached after $3$ seconds.

 **Test case 2:**  The towers are at positions $2$ and $6$. The strength after $1$, $2$ and $3$ seconds is $3$, $6$ and $9$.

- Position $1$ has a barrier of strength $3$, and the tower at position $2$ is next to it. After $1$ second, the strength is $3$, so it is reached after $1$ second.
- Positions $4$ and $5$ have barriers of strengths $2$ and $4$. The tower at position $6$ is next to position $5$. From the tower, the barriers immediately to its left have strengths $4$ and $2$, respectively. After $2$ seconds, the strength is $6$, which is at least $4$, so both are reached after $2$ seconds. After $1$ second, the strength $3$ is not enough for the barrier of strength $4$.
- Position $3$ has a barrier of strength $8$, which needs strength $8$ from either side. The strength is at least $8$ after $3$ seconds, so it is reached after $3$ seconds.
- Position $7$ has a barrier of strength $7$, and the tower at position $6$ is next to it. The strength is at least $7$ after $3$ seconds, so it is reached after $3$ seconds.

 **Test case 3:**  The only position contains a tower, so the output is $0$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T14:55:36.101Z  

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
	while(t-->0){
	    int n = sc.nextInt();
	    long p = sc.nextLong();
	    long[]arr = new long[n];
	     long[] left = new long[n];
	     long[] right = new long[n];
	     
	     long INF = Long.MAX_VALUE;
	    for(int i=0;i<n;i++){
	        arr[i] =sc.nextInt();
	        
	    }
	    long max = INF;
	    for(int i=0;i<n;i++){
	        if(arr[i] ==0){
	            max = 0;
	        }
	        else if(max!=INF){
	            max = Math.max(max,arr[i]);
	        }
	        left[i] =max;
	    }
	     max = INF;
	    for(int i=n-1;i>=0;i--){
	        if(arr[i] ==0){
	            max = 0;
	        }
	        else if(max!=INF){
	            max = Math.max(max,arr[i]);
	        }
	        right[i] =max;
	    }
	    for(int i=0;i<n;i++){
	        if(arr[i]==0){
	            System.out.print("0");
	        }
	        else{
	            long best = Math.min(left[i],right[i]);
	          long time = best/p;
	          if(best%p!=0){
	              time++;
	          }
	            System.out.print(time);
	        }
	        if(i<n-1){
	            System.out.print(" ");
	        }
	    }
	     
	    
	    System.out.println();
	}
sc.close();
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SIGTOW)