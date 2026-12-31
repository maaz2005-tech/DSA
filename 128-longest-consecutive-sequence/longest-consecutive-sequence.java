class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        Set<Integer> set=new HashSet<>();
        for(int x:nums) set.add(x);
        int ans=0;
        for(int x:set){
            if(!set.contains(x-1)){
                int len=0;
                while(set.contains(x)){
                    len+=1;
                    x++;
                }
                ans=Math.max(ans,len);
            }
        }
        return ans;
    }
}