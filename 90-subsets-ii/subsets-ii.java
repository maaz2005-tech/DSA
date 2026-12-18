class Solution {
    void solve(int[] nums,int i,List<Integer> list,Set<List<Integer>> set){
        if(i==nums.length){
            set.add(new ArrayList<>(list));
            return ;
        }
        solve(nums,i+1,list,set);
        list.add(nums[i]);
        solve(nums,i+1,list,set);
        list.remove(list.size()-1);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> set=new HashSet<>();
        solve(nums,0,new ArrayList<>(),set);
        return new ArrayList<>(set);
    }
}