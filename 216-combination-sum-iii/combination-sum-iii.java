class Solution {
    void solve(int x,int n,int k,List<Integer> list,List<List<Integer>> ans){
        if(n==0) {
            if(list.size()==k) ans.add(new ArrayList<>(list));
            return ;
        }
        if(x==10 || n<0) return ;
        solve(x+1,n,k,list,ans);
        list.add(x);
        solve(x+1,n-x,k,list,ans);
        list.remove(list.size()-1);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(1,n,k,new ArrayList<>(),ans);
        return ans;
    }
}