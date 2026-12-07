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
		        int n =sc.nextInt();
		        int sx =sc.nextInt();
		        int sy =sc.nextInt();
		        int ex =sc.nextInt();
		        int ey =sc.nextInt();
		        int bx =sc.nextInt();
		        int by =sc.nextInt();
		   
		  int moves = Math.abs(sx-ex)+Math.abs(sy-ey);
		boolean blockedInRow = (sx==ex && sx==bx) && (by>Math.min(sy,ey)  && by<Math.max(sy,ey));
		boolean blockedInRCol = (sy==ey && sy==by) && (bx>Math.min(sx,ex)  && bx<Math.max(sx,ex));
		
	if(blockedInRow || blockedInRow){
	    moves+=2;
	}
		        System.out.println(moves);
		        
		    }
		}
		sc.close();

	}
}
