
class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int sum = 0;

        // Calculate sum of first k elements
        for (int i = 0; i < k; i++) {
            sum = sum + nums[i];
        }

        int maxSum = sum;

        // Check remaining windows
        for (int i = k; i < nums.length; i++) {

            sum = sum + nums[i] - nums[i - k];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        return (double) maxSum / k;
    }
}
