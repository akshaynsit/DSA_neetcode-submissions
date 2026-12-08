class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer,Integer> map1 = new HashMap<>();
        int [] sol =new int[2];

        for(int i=0;i<nums.length;i++){
            if(map1.containsKey(nums[i])){
                sol[1] = i;
                sol[0] = map1.get(nums[i]);
                return sol;
            }
            else{
                map1.put(target-nums[i],i);
            }
        }
        return sol;
    }
}
