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
	    String ans = "NO";
	int num = sc.nextInt();
while(num>0){
    int digit = num%10;
    if(digit ==7){
        ans = "YES";
        break;
    }
    num/=10;
}
	  

	    System.out.println(ans);
	}

	sc.close();
	
	}
}
