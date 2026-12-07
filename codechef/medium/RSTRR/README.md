# RSTRR

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Rearrange the String

You are given a string $S$ consisting of lowercase English letters.

Rearrange its characters so that no two adjacent characters are equal. Every character must be used exactly as many times as it appears in $S$.

Print any valid rearrangement, or `-1` if no such rearrangement exists.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- Each test case consists of a single line containing the string $S$.
### Output Format

For each test case, print a valid rearrangement of $S$ on a separate line, or `-1` if it is impossible.

If multiple valid rearrangements exist, print any of them.

### Constraints
- $1 \le T \le 10^5$
- $1 \le |S| \le 10^5$
- $S$ consists only of lowercase English letters.
- The sum of $|S|$ over all test cases does not exceed $10^6$.
### Sample 1:
Input
Output

```
4
aabbc
zzzzx
k
aabb
```

```
abcab
-1
k
abab
```

### Explanation:

 **Test case 1:**  The string `abcab` uses two `a`, two `b` and one `c`, the same letters as `aabbc`, and no two adjacent characters are equal.

 **Test case 2:**  The string has $5$ characters, and `z` appears $4$ times. Four `z` letters need at least $3$ other characters between them, but there is only one `x`. So no valid rearrangement exists.

 **Test case 3:**  A single-character string has no adjacent pair, so `k` is valid.

 **Test case 4:**  `abab` is valid. Another valid answer is `baba`.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T14:34:39.537Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    
    static String rearrange (String s){
        int n = s.length();
        int freq[] =new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int maxFreq = 0;
        for(int f: freq){
            maxFreq = Math.max(maxFreq,f);
        }
        if(maxFreq>(n+1)/2){
            return "-1";
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->b[1]-a[1]);
            for(int i=0;i<26;i++){
                if(freq[i]>0){
                    pq.offer(new int []{i,freq[i]});
                }
            }
            
            StringBuilder ans = new StringBuilder();
            while(pq.size()>=2){
                int [] first = pq.poll();
                int [] second = pq.poll();
                ans.append((char) (first[0]+'a'));ans.append((char) (second[0]+'a'));
                first[1]--;
                second[1]--;
                if(first[1]>0){
                    pq.offer(first);
                }
                  if(second[1]>0){
                    pq.offer(second);
                }
                
            }
            if(!pq.isEmpty()){
                int [] last = pq.poll();
                ans.append((char)(last[0]+'a'));
            }
            return ans.toString();
    }
	public static void main (String[] args) throws java.lang.Exception
	{
 Scanner sc =new Scanner(System.in);
 int t =sc.nextInt();
 while(t-->0){
     String str = sc.next();
     System.out.println(rearrange(str));
 }
 sc.close();

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RSTRR)