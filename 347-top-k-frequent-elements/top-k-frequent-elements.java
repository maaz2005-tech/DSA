class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int x:nums) map.put(x,map.getOrDefault(x,0)+1);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            return a[1]-b[1];
        });
        for(int x:map.keySet()){
            pq.add(new int[]{x,map.get(x)});
            if(pq.size()>k) pq.remove();
        }
        int ans[]=new int[k];
        int i=0;
        while(!pq.isEmpty()){
            ans[i++]=pq.remove()[0];
        }
        return ans;
    }
}