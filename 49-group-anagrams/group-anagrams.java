class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        final int MOD=1_000_000_007;
        List<List<String>> ans=new ArrayList<>();
        Arrays.sort(strs,(a,b)->Integer.compare(a.length(),b.length()));
        boolean done[]=new boolean[n];
        HashMap<Integer,List<String>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int freq[]=new int[26];
            for(char ch:strs[i].toCharArray()){
                freq[ch-'a']++;
            }
            int hash=0;
            for(int j=0;j<26;j++){
                hash=(hash*52+freq[j])%MOD;
            }
            if(!map.containsKey(hash)){
                map.put(hash,new ArrayList<>());
            }
            map.get(hash).add(strs[i]);
        }
        for(int key:map.keySet()){
            ans.add(map.get(key));
        }
        return ans;
    }
}