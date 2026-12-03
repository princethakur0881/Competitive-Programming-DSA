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
	   int n =sc.nextInt();
	   String str = String.valueOf(n);
	   int sum =0;
	  for(int i=0;i<str.length();i++){
	      sum+=str.charAt(i)-'0';
	      
	  }
	  System.out.println(sum);
	}

	}
}
