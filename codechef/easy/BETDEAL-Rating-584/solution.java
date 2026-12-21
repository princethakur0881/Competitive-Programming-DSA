import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = Integer.parseInt(sc.nextLine());
	int prodOfA = 100;
	int prodOfB = 200;
	while(t-->0){
	String[] inputs = sc.nextLine().split(" ");
	int a = Integer.parseInt(inputs[0]);
	int b = Integer.parseInt(inputs[1]);
	if(prodOfA-a==prodOfB-2*b){
	    System.out.println("BOTH");
	}
	else if(prodOfA-a<prodOfB-2*b){
	    System.out.println("FIRST");
	}
	else{
	    System.out.println("SECOND");
	}
	
	    
	}
	sc.close();

	}
}
