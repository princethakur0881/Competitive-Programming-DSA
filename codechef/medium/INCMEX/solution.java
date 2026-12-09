import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static final long MOD = 998244353L;
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	while(t-->0){
	    int n = sc.nextInt();
	    int arr[] = new int[n];
	    int [] dp = new int[n];
	    int [] stack = new int[n];
	    for(int i=0;i<n;i++){
	        arr[i] = sc.nextInt();
	    }
	  int top = -1;
	    long ans = 1;
	    for(int i=n-1;i>=0;i--){
	        while(top>=0 && arr[stack[top]]<=arr[i]){
	            top--;
	        }
	        int nextGtrel = (top==-1)?-1:stack[top];
	        dp[i] =1;
	        if(nextGtrel !=-1){
	            dp[i]+=dp[nextGtrel];
	        }
	        ans = (ans*dp[i]) %MOD;
	        stack[++top]=i;
	    }
	    System.out.println(ans);
	}
sc.close();
	}
}
