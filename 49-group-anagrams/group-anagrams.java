class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        final int MOD=1_000_000_007;
        Map<Integer,List<String>> map=new HashMap<>();
        for(String s:strs){
            int hash=0;
            int freq[]=new int[26];
            for(char ch:s.toCharArray()) freq[ch-'a']++;
            for(int i=0;i<26;i++){
                hash=(hash*52+freq[i])%MOD;
            }
            map.putIfAbsent(hash,new ArrayList<>());
            map.get(hash).add(s);
        }
        List<List<String>> ans=new ArrayList<>();
        for(int x:map.keySet()){
            ans.add(map.get(x));
        }
        return ans;
    }
}