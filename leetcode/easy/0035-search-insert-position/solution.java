class Solution {
    static int binarySearch(int nums[],int target,int left,int right){
        if(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid] <target)  return binarySearch(nums,target,mid+1,right);
            else if(nums[mid]>target)  return binarySearch(nums,target,left,mid-1);
            else {
                return mid;
            }
            
        }
        return left;
    }
    public int searchInsert(int[] nums, int target) {
         return  binarySearch(nums,target,0,nums.length-1);
      
    }
}