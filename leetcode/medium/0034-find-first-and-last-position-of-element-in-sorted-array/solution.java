class Solution {
    public int[] searchRange(int[] nums, int target) {
        if(nums.length==0)return new int[]{-1,-1};
        if(nums.length==1) return new int []{0,-1};
        int n = nums.length;
        int left = 0;
        int right = n-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                return new int[]{mid-1,mid};
            }
            else if(nums[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
            
        }
        return new int[]{-1,-1};
    }
    //     return new int[] {findFirst(nums, target), findLast(nums, target)};
    // }

    // private int findFirst(int[] nums, int target) {
    //     int left = 0, right = nums.length - 1;
    //     int ans = -1;

    //     while (left <= right) {
    //         int mid = left + (right - left) / 2;

    //         if (nums[mid] == target) {
    //             ans = mid;
    //             right = mid - 1; // search left half
    //         } else if (nums[mid] < target) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }

    //     return ans;
    // }

    // private int findLast(int[] nums, int target) {
    //     int left = 0, right = nums.length - 1;
    //     int ans = -1;

    //     while (left <= right) {
    //         int mid = left + (right - left) / 2;

    //         if (nums[mid] == target) {
    //             ans = mid;
    //             left = mid + 1; // search right half
    //         } else if (nums[mid] < target) {
    //             left = mid + 1;
    //         } else {
    //             right = mid - 1;
    //         }
    //     }

    //     return ans;
    // }
}