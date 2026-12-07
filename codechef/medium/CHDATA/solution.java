import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc= new Scanner(System.in);
	int f = sc.nextInt();
	int c = sc.nextInt();
	int g = sc.nextInt();
	
	int planA  =f;
	int planB  = c*g;
	if(planA<planB){
	    System.out.println("A");
	}
	else if(planB<planA){
	    System.out.println("B");
	}
	else{
	    System.out.println("EQUAL");
	}

	}
}
