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
	    long p = sc.nextLong();
	    long[]arr = new long[n];
	     long[] left = new long[n];
	     long[] right = new long[n];
	     
	     long INF = Long.MAX_VALUE;
	    for(int i=0;i<n;i++){
	        arr[i] =sc.nextInt();
	        
	    }
	    long max = INF;
	    for(int i=0;i<n;i++){
	        if(arr[i] ==0){
	            max = 0;
	        }
	        else if(max!=INF){
	            max = Math.max(max,arr[i]);
	        }
	        left[i] =max;
	    }
	     max = INF;
	    for(int i=n-1;i>=0;i--){
	        if(arr[i] ==0){
	            max = 0;
	        }
	        else if(max!=INF){
	            max = Math.max(max,arr[i]);
	        }
	        right[i] =max;
	    }
	    for(int i=0;i<n;i++){
	        if(arr[i]==0){
	            System.out.print("0");
	        }
	        else{
	            long best = Math.min(left[i],right[i]);
	          long time = best/p;
	          if(best%p!=0){
	              time++;
	          }
	            System.out.print(time);
	        }
	        if(i<n-1){
	            System.out.print(" ");
	        }
	    }
	     
	    
	    System.out.println();
	}
sc.close();
	}
}
