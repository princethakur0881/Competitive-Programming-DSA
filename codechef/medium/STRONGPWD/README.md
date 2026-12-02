# STRONGPWD

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Strong Password

Aaryan and Kshitij are taking part in Shaastra's Reverse Coding contest.
To sign in, Aaryan needs the randomly generated password sent to his smail, but Kshitij may have made a typo while noting it down.

The portal only accepts a password if no letter appears three times in a row. For example, `abbab` and `aabbaa` are accepted, but `abbbc` and `zzzz` are not.

You are given the noted password $S$ of length $N$. In one operation, you may replace any character of $S$ with any lowercase English letter. Find the minimum number of operations needed to make $S$ acceptable.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input. The first line of each test case contains a single integer $N$ — the length of the password. The second line contains the string $S$.
### Output Format

For each test case, output on a new line the minimum number of operations needed to make the password acceptable.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 100$
- $|S| = N$
- $S$ consists of lowercase English letters.
### Sample 1:
Input
Output

```
4
6
aaabbb
5
abcde
7
aaaaaaa
10
xxxxyyzzzz

```

```
2
0
2
2

```

### Explanation:

 **Test case 1:**  Two operations can turn `aaabbb` into `acacbb`, which is accepted. It can be shown that one operation is not enough.

 **Test case 2:**  `abcde` is already accepted.

 **Test case 3:**  Two operations can turn `aaaaaaa` into `abaabaa`. It can be shown that one operation is not enough.

 **Test case 4:**  Two operations can turn `xxxxyyzzzz` into `xaxxyyzazz`. It can be shown that one operation is not enough.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T14:51:08.887Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    if(!sc.hasNextInt()) return;
	    int t = sc.nextInt();
	    while(t-->0){
	        int n = sc.nextInt();
	        String s = sc.next();
	        int opt = 0;
	        int count = 1;
	        for(int i=1;i<n;i++){
	            if(s.charAt(i)==s.charAt(i-1)){
	                count++;
	            }
	            else{
	                opt+=count/3;
	                count=1;
	            }
	        }
	        opt+=count/3;
	        System.out.println(opt);
	    }
	    sc.close();
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/STRONGPWD)