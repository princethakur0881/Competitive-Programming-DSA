import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int lowerBound(long[] pref,long target, int m){
        int l=0;
        int r =m;
        while(l<r){
            int mid = l+(r-l)/2;
            if(pref[mid]>=target){
                r= mid;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
Scanner sc = new Scanner(System.in);
StringBuilder out = new StringBuilder();
int t = sc.nextInt();
while(t-->0){
    int n =sc.nextInt();
    int m = sc.nextInt();
    int []freq = new int[n+2];
    for(int i=0;i<n;i++){
        freq[sc.nextInt()]++;
    }
    int brr[] = new int[m];
     for(int i=0;i<m;i++){
        brr[i] = sc.nextInt();
    }
    Arrays.sort(brr);
    long [] pref = new long[m+1];
      for(int i=1;i<=m;i++){
        pref[i] = pref[i-1]+brr[m-i];
    }
    int suffix[] = new int[n+2];
      for(int i=n;i>=1;i--){
    suffix[i] = suffix[i+1]+freq[i];
    }
    int ans = Integer.MAX_VALUE;
    int k = lowerBound(pref,n,m);
    if(k<=m){
        ans =k;
        }
          for(int j=0;j<m;j++){
              int power = brr[m-1-j];
              int remain = suffix[power+1];
              if(pref[m]-power<remain){
                  continue;
              }
              int l= 0;
              int r =m-1;
              while(l<r){
                  int mid = l+(r-l)/2;
                  long sum;
                  if(mid<=j){
                      sum = pref[mid];
                      
                  }else{
                      sum = pref[mid+1]-power;
                      
                  }
                  if(sum>=remain){
                      r = mid;
                      
                  }else{
                      l=mid+1;
                  }
              }
       ans = Math.min(ans,1+l);
    }
    out.append(ans==Integer.MAX_VALUE?-1:ans)
    .append("\n");
    
}
System.out.print(out);

	}
}
