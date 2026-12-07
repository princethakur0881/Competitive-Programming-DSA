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
		  if(sx==ex && ex==bx){
		      if((by>sy && by<ey) ||(by>ey &&by<sy)){
		          moves+=2;
		      }
		  }
		        else if(sy==ey && ey==by){
		            if((by>sx && bx<ex) || (bx>ex && bx<sx)){
		                moves+=2;
		            }
		        }
		        System.out.println(moves);
		        
		    }
		}
		sc.close();

	}
}
