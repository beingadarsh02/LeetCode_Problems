class Solution {
    public boolean canJump(int[] nums) {
        int newarr = 0;
        for(int i=0; i<nums.length; i++){
            if( i > newarr){
                return false;
            }
            newarr = Math.max(newarr, i+nums[i]);

            

        }
    return true;

        
    }
}