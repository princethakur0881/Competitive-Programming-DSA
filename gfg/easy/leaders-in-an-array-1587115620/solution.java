class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
      ArrayList<Integer> ans = new ArrayList<>();
      if(arr.length==0) return ans;
      int maxToRight = arr[arr.length-1];
      ans.add(maxToRight);
      for(int i=arr.length-2;i>=0;i--){
          if(arr[i]>=maxToRight){
              maxToRight = arr[i];
              ans.add(maxToRight);
          }
      }
      Collections.sort(ans,(a,b)->b-a);
      return ans;
        
    }
}
