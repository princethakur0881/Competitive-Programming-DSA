# FAVOURITENUM - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T10:45:00.436Z  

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
	   // int n =sc.nextInt();
	   // int sum =0;
	   // while(n>0){
	   //     int digit = n%10;
	   //     sum+=digit;
	   //     n/=10;
	   // }
	   // System.out.println(sum);
	  
	   String str = String.valueOf(sc.nextInt());
	   int sum =0;
	  for(int i=0;i<str.length();i++){
	      sum+=str.charAt(i)-'0';
	      
	  }
	  System.out.println(sum);
	}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FAVOURITENUM)