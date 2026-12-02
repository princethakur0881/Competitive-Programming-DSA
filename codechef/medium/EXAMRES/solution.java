import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t  = sc.nextInt();
	int u = sc.nextInt();
	int v = sc.nextInt();
	
	if(t>=35 && u>=35 && v>=35 && (t+u+v)>=120){
	    System.out.println("PASS");
	}
	else{
	    System.out.println("FAIL");
	}

	}
}
