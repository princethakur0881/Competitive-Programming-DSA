# STSUM

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Subtree Sum

You are given a tree with $N$ nodes, numbered from $1$ to $N$,  **rooted at node $1$**.

The  **subtree**  of a node $i$ consists of node $i$ and  **all of its descendants**. The  **subtree sum**  of node $i$ is the  **sum of the numbers (labels) of all nodes in its subtree**.

Find the subtree sum of  **every**  node.

### Input Format
- The first line contains a single integer $N$: the number of nodes.
- Each of the next $N - 1$ lines contains two space-separated integers $u_i$ and $v_i$, denoting an undirected edge between nodes $u_i$ and $v_i$.
### Output Format

Print  **one line**  with $N$ space-separated integers: the subtree sums of nodes $1, 2, \ldots, N$,  **in this order**.

The answer can be as large as about $5 \cdot 10^{9}$, so use a  **64-bit integer**.

### Constraints
- $1 \le N \le 10^{5}$
- $1 \le u_i, v_i \le N$
- The given edges form a valid tree (it is connected, with no repeated edges and no self-loops).
### Sample 1:
Input
Output

```
7 
1 2
1 4
2 5
2 3
2 6
4 7
```

```
28 16 3 11 5 6 7
```

### Explanation:
- Node $1$: all nodes, $1+2+3+4+5+6+7 = \mathbf{28}$.
- Node $2$: nodes $2, 3, 5, 6$, so $\mathbf{16}$.
- Node $4$: nodes $4, 7$, so $\mathbf{11}$.
- Nodes $3, 5, 6, 7$ are leaves, so each subtree sum is the node's own number.
### Sample 2:
Input
Output

```
4
1 2
2 3
3 4
```

```
10 9 7 4
```

### Explanation:

The tree is a path $1 - 2 - 3 - 4$. The subtree of node $2$ is $\{2, 3, 4\}$, giving $9$, and so on.

### Sample 3:
Input
Output

```
1
```

```
1
```

### Explanation:

There is a single node and no edges. Its subtree sum is $\mathbf{1}$.

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T14:14:22.598Z  

```c_cpp
#include <bits/stdc++.h>

using namespace std;
vector<vector<int>> adj;
vector<long, long> subTree_sum;
void dfs(int u, int parent){
    subTree_sum[u] =u;
    for(int v: adj[u]){
        if(v!=parent){
            dfs(v,u);
            subTree_sum[u]+=subTree_sum[v];
        }
    }
}
int main() {
ios_base::sync_with_studio(false);
cin.tie(NULL);

int n;
if(!(cin>>n))return 0;
adj.assign(n+1,{});
subTree_sum.assign(n+1,0);
for(int i=0;i<n-1;++i){
    int u,v;
    cin>>u>>v;
    adj[u].push_back(v);
    adj[v].push.back(u);
}
    dfs(1,0);
    for(int i=1;i<=n;++i){
        cout<<subTree_sum[i]<<(i==n ?'\n':' ');
    }
    cout<<"\n";
    
return 0;

}

```

---

[View on CodeChef](https://www.codechef.com/problems/STSUM)