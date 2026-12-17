class Solution {
    void solve(int nums[],int i,int target,List<Integer> list,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return ;
        }
        if(target<0 || i==nums.length) return ;
        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]) continue;
            list.add(nums[j]);
            solve(nums,j+1,target-nums[j],list,ans);
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n=candidates.length;
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        solve(candidates,0,target,new ArrayList<>(),ans);
        return ans;
    }
}