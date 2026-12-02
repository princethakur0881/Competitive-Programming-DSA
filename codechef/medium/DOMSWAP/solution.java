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
		    int x = sc.nextInt();
		    int y = sc.nextInt();
		    long[] arr= new long[n+1];
		    for(int i=1;i<=n;i++){
		        arr[i]=sc.nextInt();
		    }
		    int [] brr = new int[n+1];
		    for(int i=1;i<=n;i++){
		        brr[i] =sc.nextInt();
		    }
		    int miniB  = Math.min(brr[x],brr[y]);
		    int mixiB = Math.max(brr[x],brr[y]);
		    
		    long mid = 0;
		    for(int i=0;i<=n;i++){
		        if(brr[i]>miniB && brr[i]<mixiB){
		            mid+=arr[i];
		        }
		    }
		    long answers = (arr[x]*arr[y])+(arr[x]+arr[y])*mid;
		    System.out.println(answers);
		}

	}
}
