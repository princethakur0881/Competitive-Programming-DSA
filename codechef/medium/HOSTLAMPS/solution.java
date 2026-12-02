import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	if (!sc.hasNextInt()) return;
	int t = sc.nextInt();
	while(t-->0){
	    int n = sc.nextInt();
	    boolean [] lamps = new boolean[n+1];
	    for(int k=1;k<=n;k++){
	        for(int j=k;j<=n;j+=k){
	            lamps[j] = !lamps[j];
	        }
	        if(lamps[k]&&k+1<=n){
	            lamps[k+1]= !lamps[k+1];
	        }
	    }
	    int count = 0;
	    for(int i=1;i<=n;i++){
	        if(lamps[i]){
	            count++;
	        }
	    }
	    System.out.println(count);
	}
	sc.close();

	}
}
