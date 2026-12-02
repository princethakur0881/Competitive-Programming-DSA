# LIGHTSOUT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lights Out

The lights on the spaceship are out! The ship has $N$ rooms connected by $N - 1$ corridors, so that every room can be reached from every other room.

Two crewmates are standing in different rooms: Crewmate 1 in room $A$ and Crewmate 2 in room $B$. They want to swap rooms, so Crewmate 1 must end up in room $B$ and Crewmate 2 in room $A$.

Every second, each crewmate either stays where they are or walks along one corridor to an adjacent room. Both crewmates choose independently, and both moves happen at the same time.

Since they can't see in the dark:

- they must never be in the same room at the end of a second, and
- they must never walk along the same corridor in opposite directions during the same second.

A crewmate may walk into the room that the other crewmate is leaving during that same second.

Find the minimum number of seconds the crewmates need to swap rooms, or report $-1$ if it is impossible.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of multiple lines of input. The first line of each test case contains three space-separated integers $N$, $A$ and $B$ — the number of rooms and the starting rooms of Crewmate 1 and Crewmate 2. The next $N - 1$ lines each contain two space-separated integers $u$ and $v$, denoting a corridor between rooms $u$ and $v$.
### Output Format

For each test case, output on a new line the minimum number of seconds needed for the crewmates to swap rooms, or $-1$ if it is impossible.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq A, B \leq N$ and $A \neq B$
- $1 \leq u, v \leq N$
- Every room can be reached from every other room using the corridors.
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
3 1 3
1 2
2 3
4 2 3
1 2
1 3
4 1
7 1 6
1 2
2 3
3 4
4 5
5 6
2 7
6 4 1
1 4
1 2
2 3
2 5
6 2

```

```
-1
4
9
5

```

### Explanation:

 **Test case 1:**  It can be shown that the crewmates cannot swap rooms.

 **Test case 2:**  One optimal plan, listing the rooms of Crewmate 1 and Crewmate 2 at the end of each second:

- Second $1$: rooms $1$ and $3$.
- Second $2$: rooms $4$ and $1$.
- Second $3$: rooms $1$ and $2$.
- Second $4$: rooms $3$ and $2$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T16:12:36.783Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int [] bfs(int st,int n,List<Integer>[] adj){
        int d []= new int[n+1];
        Arrays.fill(d,-1);
        Queue<Integer>  q = new LinkedList<>();
        d[st]=0;
        q.add(st);
        while(!q.isEmpty()){
            int u = q.poll();
            for(int v:adj[u]){
                if(d[v]== -1){
                    d[v] = d[u]+1;
                    q.add(v);
                    
                }
            }
        }
        return d;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	while(t-->0){
	    int n = sc.nextInt();
	    int a = sc.nextInt();
	    int b = sc.nextInt();
	    List<Integer> []adj = new ArrayList[n+1];
	    for(int i=1;i<=n;i++) adj[i] = new ArrayList<>();
	        for(int i=0;i<n-1;i++){
	            int u=sc.nextInt();
	            int v = sc.nextInt();
	            adj[u].add(v);
	            adj[v].add(u);
	        }
	        int [] dA = bfs(a,n,adj);
	        int [] dB = bfs(b,n,adj);
	        
	        
	        long ans = Long.MAX_VALUE;
	        for(int v =1;v<=n;v++){
	            if(adj[v].size()>=3){
	                long cost = (dA[v]==dB[v])?2L * dA[v]+2:2L*Math.max(dA[v],dB[v])+1;
	                ans = Math.min(ans,cost);
	            }
	    }
	    System.out.println(ans==Long.MAX_VALUE ? -1:ans);
	}

	
}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/LIGHTSOUT)