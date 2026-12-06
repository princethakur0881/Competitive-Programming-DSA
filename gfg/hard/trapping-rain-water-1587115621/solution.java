class Solution {
    public int maxWater(int arr[]) {
    int n =arr.length;
           int l =0;
           int r =n-1;
           int lMax = 0,rMax =0;
           int totalWater =0;
           while(l<r){
   if(arr[l]<arr[r]){
       if(arr[l]>=lMax){
           lMax = arr[l];
       }else{
           totalWater += lMax -arr[l];

       }
       l++;
   }
   else{
       if(arr[r]>=rMax){
           rMax = arr[r];
       }
       else{
           totalWater += rMax-arr[r];
       }
       r--;
   }

           }
   return totalWater;
    }
}
