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
	    int[] arr = new int[n];
	    boolean[] seen = new boolean[n+1];
	    boolean ok = true;
	    for(int i=0;i<n;i++){
	        arr[i] = sc.nextInt();
	        if(arr[i]>0){
	            if(seen[arr[i]]) ok = false;
	            seen[arr[i]] = true;
	        }
	    }
	    int [ ]res = new int[n];
	    int l=0;
	    int r=n-1;
	    int hi=n;
	    while(l<r && ok){
	        int lo = hi-1;
	        if((arr[l]!=0 &&arr[l]!=hi && arr[l] !=lo)||(arr[r]!=0 && arr[r]!=hi  && arr[r] !=lo)){
	            ok = false;
	        }
	        else if(arr[l] ==hi || arr[r] ==lo){
	            res[l] = hi;
	            res[r] = lo;
	        }
	        else{
	            res[l] = lo;
	            res[r] = hi;
	        }
	        hi-=2;
	        l++;
	        r--;
	    }
	    if(l==r && ok){
	        if(arr[l] !=0 && arr[l] !=1)ok = false;
	        else res[l] =1;
	        
	    }
	    if(!ok){
	        System.out.println(-1);
	    }
	    else{
	        StringBuilder sb = new StringBuilder();
	        for(int x:res)
	            sb.append(x).append(" ");
	            System.out.println(sb.toString().trim());
	        
	    }
	}
sc.close();
	}
}
