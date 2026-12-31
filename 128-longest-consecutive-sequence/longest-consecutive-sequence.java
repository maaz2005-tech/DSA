class Solution {
    int solve(Set<Integer> set,Set<Integer> vis,int x){
        if(!set.contains(x) || vis.contains(x)) return 0;
        vis.add(x);
        return 1+solve(set,vis,x+1)+solve(set,vis,x-1);
    }
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        Set<Integer> set=new HashSet<>();
        for(int x:nums) set.add(x);
        int ans=0;
        Set<Integer> vis=new HashSet<>();
        for(int x:set){
            if(!vis.contains(x)){
                ans=Math.max(ans,solve(set,vis,x));
            }
        }
        return ans;
    }
}