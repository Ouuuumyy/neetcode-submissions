class Solution {
    public boolean canJump(int[] nums) {
        int farthest  = 0;
        if(nums.length == 0 || nums.length == 1)
            return true;
        for(int i = 0; i < nums.length; i++)
        {
            if(farthest < i)
                return false;
            farthest = Math.max(farthest, i + nums[i]);
            if(farthest >= nums.length - 1)
                return true;

        }
        return false;
    }
}