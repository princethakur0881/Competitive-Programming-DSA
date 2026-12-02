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
	     long k = sc.nextLong();
	     long arr[] = new long[n];
	     for(int i=0;i<n;i++){
	         arr[i] = sc.nextLong();
	     }
	     int cnt =0;
	     boolean ok = false;
	     for(int j=0;j<n;j++){
	         if(arr[j] ==1) continue;
	         boolean  comprime = true;
	         long l=1;
	         for(int i=0;i<n;i++){
	             if(i==j) continue;
	             if(gcd(arr[j],arr[i]) !=1){
	                 comprime =false;
	                 break;
	             }
	             long g = gcd(l,arr[i]);
	             if(l/g>k/ arr[i]) l=k+1;
	             else  l =(l/g) * arr[i];
	         }
	         if(comprime){
	             cnt++;
	             if(l<=k) ok =true;
	         }
	     }
	     System.out.println(ok && cnt %2 ==1 ? "Alice":"Bob");
	 }
	 

	}
	static long gcd(long a, long b){
	    return b==0?a:gcd(b,a%b);
	}
	static long lcm(long a, long b,long k){
	    if(a>k || b>k) return k+1;
	    long x=a/gcd(a,b);
	    return x>k/b?k+1:x*b;
	}
}
