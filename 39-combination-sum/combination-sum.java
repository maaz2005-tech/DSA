class Solution {
    void solve(int nums[],int i,int target,List<Integer> list,Set<List<Integer>> ans){
        if(i>=nums.length || target<0) return ;
        if(target==0){
            ans.add(new ArrayList<>(list));
        }
        solve(nums,i+1,target,list,ans);
        list.add(nums[i]);
        solve(nums,i,target-nums[i],list,ans);
        list.remove(list.size()-1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // Arrays.sort(candidates);
        Set<List<Integer>> ans=new HashSet<>();
        solve(candidates,0,target,new ArrayList<>(),ans);
        return new ArrayList<>(ans);
    }
}