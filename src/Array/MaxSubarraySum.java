package Array;

// Problem: Maximum Sum Subarray of Size K
// Platform: GeeksforGeeks
// Link: https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1

// Approach: Fixed Size Sliding Window
// Time Complexity: O(n)
// Space Complexity: O(1)

// Calculate the sum of the first k elements.
// Then slide the window by removing the outgoing element
// and adding the incoming element.

public class MaxSubarraySum {

    public static void main(String[] args) {

    }

    class Solution {

        public int maxSubarraySum(int[] arr, int k) {
            // arr = [100,200,300,400]
            int n = arr.length;
            int low=0 ,high=k-1;
            int sum = 0;

            //calculating the size of first window
            for(int i=0; i<k; i++){
                sum = sum + arr[i];
            }

            int res = 0;
            while(high < n){
                //slide the window
                low++;
                high++;

                if(high==n) break;

                sum=sum-arr[low-1];
                sum=sum+arr[high];

                res = Math.max(res,sum);

            }
            return res;
        }

    }
}