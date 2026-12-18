class Solution {
    void solve(int[] nums,int i,List<Integer> list,List<List<Integer>> ans){
        ans.add(new ArrayList<>(list));
        if(i==nums.length){
            return ;
        }
        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]) continue;
            list.add(nums[j]);
            solve(nums,j+1,list,ans);
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        solve(nums,0,new ArrayList<>(),ans);
        return ans;
    }
}