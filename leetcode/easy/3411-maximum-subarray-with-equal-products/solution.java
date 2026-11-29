class Solution {
    public int maxLength(int[] nums) {
        int maxLength = 0;

        for (int left = 0; left < nums.length; left++) {
            long product = 1;
            long lcm = 1;
            long gcd = 0;

            for (int right = left; right < nums.length; right++) {
                long value = nums[right];

                product *= value;
                gcd = gcd(gcd, value);
                lcm = lcm / gcd(lcm, value) * value;

                if (product == gcd * lcm) {
                    maxLength = Math.max(maxLength, right - left + 1);
                }
            }
        }

        return maxLength;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}