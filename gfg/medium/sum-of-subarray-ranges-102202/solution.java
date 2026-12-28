class Solution {
    public int subarrayRanges(int[] arr) {
       int n = arr.length;

           int[] stack = new int[n];

           long maxSum = sumSubarrayExtremes(arr, n, stack, true);

           long minSum = sumSubarrayExtremes(arr, n, stack, false);

           return (int) (maxSum - minSum);

       }



       private long sumSubarrayExtremes(int[] arr, int n, int[] stack, boolean isMax) {

           long total = 0;

           int top = -1;



           for (int i = 0; i <= n; i++) {

               while (top != -1 && (i == n || (isMax ? arr[stack[top]] <= arr[i] : arr[stack[top]] >= arr[i]))) {

                   int mid = stack[top--];

                   int left = mid - (top == -1 ? -1 : stack[top]);

                   int right = i - mid;

                   total += (long) arr[mid] * left * right;

               }

               if (i < n) {

                   stack[++top] = i;

               }

           }



           return total;
    }
}