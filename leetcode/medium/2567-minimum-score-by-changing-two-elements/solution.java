import java.util.Arrays;

class Solution {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        int changeFirstTwo = nums[n - 1] - nums[2];
        int changeLastTwo = nums[n - 3] - nums[0];
        int changeOneAtEachEnd = nums[n - 2] - nums[1];

        return Math.min(changeFirstTwo,
               Math.min(changeLastTwo, changeOneAtEachEnd));
    }
}