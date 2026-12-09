import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		if(sc.hasNextInt()){
		int t = sc.nextInt();
		while(t-->0){
		    int n = sc.nextInt();
		    int arr[] = new int[n];
		        int minCost = Integer.MAX_VALUE;
		    for(int i=0;i<n;i++){
		        arr[i] = sc.nextInt();
		        if(arr[i]<minCost){
		            minCost=arr[i];
		        }
		    }
		    int totalCost = 0;
		    int tradeCost = 2*minCost;
		    for(int i=0;i<n;i++){
		        totalCost += Math.min(arr[i],tradeCost);
		    }
		    System.out.println(totalCost);
		
		    
		}
}
sc.close();
	}
}
