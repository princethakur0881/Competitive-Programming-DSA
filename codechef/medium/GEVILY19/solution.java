import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	if(!sc.hasNextInt())return;
	int n = sc.nextInt();
	int arr[] = new int[n];
	for(int i=0;i<n;i++ ){
	    arr[i] = sc.nextInt();
	}
	int switches =0;
	for(int i=0;i<n-1;i++){
	    if(arr[i]%2!=0&& arr[i+1]%2==0){
	        switches++;
	    }
	}
	System.out.println(switches);
	sc.close();

	}
}
