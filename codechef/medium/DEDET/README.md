# DEDET

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Delivery Detour

A city is laid out as an $n \times n$ grid of blocks. The block in row $x$ and column $y$ is denoted by $(x, y)$, where both $x$ and $y$ range from $1$ to $n$.

A delivery rider starts at block $(s_x, s_y)$ and must deliver a parcel to block $(e_x, e_y)$. One block, $(b_x, b_y)$, is closed for road work. These three blocks are distinct.

In one move, the rider goes to a neighbouring block above, below, to the left or to the right. The rider cannot leave the city, and cannot enter the closed block.

Find the minimum number of moves the rider needs to reach the destination. It is always possible.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- Each test case consists of a single line containing seven space-separated integers $n, s_x, s_y, e_x, e_y, b_x, b_y$.
### Output Format

For each test case, print the minimum number of moves on a separate line.

### Constraints
- $1 \le T \le 1000$
- $2 \le n \le 20$
- $1 \le s_x, s_y, e_x, e_y, b_x, b_y \le n$
- The blocks $(s_x, s_y)$, $(e_x, e_y)$ and $(b_x, b_y)$ are pairwise distinct.
### Sample 1:
Input
Output

```
3
4 2 1 2 4 2 3
3 1 1 3 3 2 2
5 1 3 5 3 3 3

```

```
5
4
6
```

### Explanation:

In the diagrams, `S` is the start, `D` is the destination, `X` is the closed block and `.` is any other block.

 **Test case 1:**  The city has $4$ rows and $4$ columns.

```
....
S. X D
....
....

```

The rider cannot go straight along row $2$. One shortest route is $(2, 1) \to (1, 1) \to (1, 2) \to (1, 3) \to (1, 4) \to (2, 4)$, which takes $5$ moves.

 **Test case 2:**  The city has $3$ rows and $3$ columns.

```
S..
. X.
.. D

```

The closed block is in the middle, but the rider can go around it. One shortest route is $(1, 1) \to (1, 2) \to (1, 3) \to (2, 3) \to (3, 3)$, which takes $4$ moves.

 **Test case 3:**  The city has $5$ rows and $5$ columns.

```
.. S..
.....
.. X..
.....
.. D..

```

The rider cannot go straight down column $3$. One shortest route is $(1, 3) \to (1, 4) \to (2, 4) \to (3, 4) \to (4, 4) \to (5, 4) \to (5, 3)$, which takes $6$ moves.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T13:47:29.217Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		if(sc.hasNextInt()){
		    int t = sc.nextInt();
		    while(t-->0){
		        int n =sc.nextInt();
		        int sx =sc.nextInt();
		        int sy =sc.nextInt();
		        int ex =sc.nextInt();
		        int ey =sc.nextInt();
		        int bx =sc.nextInt();
		        int by =sc.nextInt();
		  
		  int moves = Math.abs(sx-ex)+Math.abs(sy-ey);
		  if(sx==ex && ex==bx){
		      if((by>sy && by<ey) ||(by>ey &&by<sy)){
		          moves+=2;
		      }
		  }
		        else if(sy==ey && ey==by){
		            if((by>sx && bx<ex) || (bx>ex && bx<sx)){
		                moves+=2;
		            }
		        }
		        System.out.println(moves);
		        
		    }
		}
		sc.close();

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DEDET)