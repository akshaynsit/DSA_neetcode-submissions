class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int res=0;
        for(int num:set){
            if(!set.contains(num-1)){
                int localRes = 1;
                while(set.contains(num+localRes)){
                    localRes++;
                }
                res = Math.max(localRes,res);
            }
            
        }
        return res;
    }
}
