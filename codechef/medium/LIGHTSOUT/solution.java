import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int [] bfs(int st,int n,List<Integer>[] adj){
        int d []= new int[n+1];
        Arrays.fill(d,-1);
        Queue<Integer>  q = new LinkedList<>();
        d[st]=0;
        q.add(st);
        while(!q.isEmpty()){
            int u = q.poll();
            for(int v:adj[u]){
                if(d[v]== -1){
                    d[v] = d[u]+1;
                    q.add(v);
                    
                }
            }
        }
        return d;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	while(t-->0){
	    int n = sc.nextInt();
	    int a = sc.nextInt();
	    int b = sc.nextInt();
	    List<Integer> []adj = new ArrayList[n+1];
	    for(int i=1;i<=n;i++) adj[i] = new ArrayList<>();
	        for(int i=0;i<n-1;i++){
	            int u=sc.nextInt();
	            int v = sc.nextInt();
	            adj[u].add(v);
	            adj[v].add(u);
	        }
	        int [] dA = bfs(a,n,adj);
	        int [] dB = bfs(b,n,adj);
	        
	        
	        long ans = Long.MAX_VALUE;
	        for(int v =1;v<=n;v++){
	            if(adj[v].size()>=3){
	                long cost = (dA[v]==dB[v])?2L * dA[v]+2:2L*Math.max(dA[v],dB[v])+1;
	                ans = Math.min(ans,cost);
	            }
	    }
	    System.out.println(ans==Long.MAX_VALUE ? -1:ans);
	}

	
}
}
