class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        Set<Integer> set=new HashSet<>();
        int max=1;
        for(int x:nums){
            set.add(x);
            max=Math.max(max,x);
        } 
        int x=1;
        while(x<=max){
            if(!set.contains(x)) return x;
            x++;
        }
        return x;
    }
}