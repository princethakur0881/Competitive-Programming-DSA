class Solution {
    static int binarySearch(int []arr,int target,int low,int high){
        if(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target)return mid;
            else if(arr[mid]<=target) return binarySearch(arr,target,mid+1,high);
            else return binarySearch(arr,target,low, mid-1);
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        return binarySearch(nums,target,0,nums.length-1);
    }
}