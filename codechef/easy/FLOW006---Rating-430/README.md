# FLOW006 - Rating 430

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T10:31:40.438Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            if(a!=b && a!=c &&b!=c ){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FLOW006)