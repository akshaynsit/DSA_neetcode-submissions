class Solution {
    public int maxSubArray(int[] nums) {
        int res = Integer.MIN_VALUE;
        int n = nums.length;
        int localsum =0;
        for(int i=0;i<n;i++){
            localsum = Math.max(nums[i],localsum+nums[i]);
            res = Math.max(localsum,res);
        }
        return res;
    }
}
