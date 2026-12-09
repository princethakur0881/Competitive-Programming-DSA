import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{ static final long INF = Long.MAX_VALUE;
static final long NEGINF = Long.MIN_VALUE;
	public static void main (String[] args) throws java.lang.Exception
	{
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();
StringBuilder ans = new StringBuilder();
while(t-->0){
    int n = sc.nextInt();
    int q = sc.nextInt();
    int arr[] =new int[n];
    for(int i=0;i<n;i++){
        arr[i] =sc.nextInt();
    }
    Arrays.sort(arr);
    long[] minEven =new long[n+1];
    long maxOdd[] = new long[n+1];
minEven[0] = INF;
maxOdd[0] =NEGINF;
long s = 0;
for(int i=0;i<n;i++){
    minEven[i+1] = minEven[i];
    maxOdd[i+1] = maxOdd[i];
    
    long val = arr[n-1-i];
    if(i%2==0){
        minEven[i+1] = Math.min(minEven[i+1],val-s);
    }
    else{
        maxOdd[i+1] = Math.max(maxOdd[i+1],s-val);
    }
    s = val-s;
    
    while(q-->0){
        long k = sc.nextInt();
        int l = 0;
        int h =n;
        while(l<h){
            int mid =l+(h-l)/2;
            if(k<minEven[mid] && k>maxOdd[mid]){
                l =mid;
                
            }
            else{
                h=mid-1;
            }
        }
        ans.append(l).append(' ');
        
    }
    ans.append('\n');
}
}
System.out.print(ans);

	}
}
