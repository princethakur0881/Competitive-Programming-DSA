import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    
    static String rearrange (String s){
        int n = s.length();
        int freq[] =new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int maxFreq = 0;
        for(int f: freq){
            maxFreq = Math.max(maxFreq,f);
        }
        if(maxFreq>(n+1)/2){
            return "-1";
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->b[1]-a[1]);
            for(int i=0;i<26;i++){
                if(freq[i]>0){
                    pq.offer(new int []{i,freq[i]});
                }
            }
            
            StringBuilder ans = new StringBuilder();
            while(pq.size()>=2){
                int [] first = pq.poll();
                int [] second = pq.poll();
                ans.append((char) (first[0]+'a'));ans.append((char) (second[0]+'a'));
                first[1]--;
                second[1]--;
                if(first[1]>0){
                    pq.offer(first);
                }
                  if(second[1]>0){
                    pq.offer(second);
                }
                
            }
            if(!pq.isEmpty()){
                int [] last = pq.poll();
                ans.append((char)(last[0]+'a'));
            }
            return ans.toString();
    }
	public static void main (String[] args) throws java.lang.Exception
	{
 Scanner sc =new Scanner(System.in);
 int t =sc.nextInt();
 while(t-->0){
     String str = sc.next();
     System.out.println(rearrange(str));
 }
 sc.close();

	}
}
