class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map1 = new HashMap<>();
        //Give min heap
        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>(
            (a,b)->a.getValue()-b.getValue());  
        int[] result = new int[k];
        int n = nums.length;
        for(int i =0;i<n;i++){
            map1.put(nums[i],map1.getOrDefault(nums[i],0)+1 );
            //map1.put(nums[i], map1.getOrDefault(nums[i], 0) + 1);
        }
        
        for(Map.Entry<Integer,Integer>q1 : map1.entrySet()){
            pq.offer(q1);
            if(pq.size() >k){
                pq.poll();
            }
        }
        int i=0;
        while(!pq.isEmpty()){
            result[i++] = pq.poll().getKey();
        }
        // System.out.println(map1);
        // System.out.println(pq);
        return result;
    }
}
