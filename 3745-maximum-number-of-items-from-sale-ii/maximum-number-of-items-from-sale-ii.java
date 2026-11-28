class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int freq[]=new int[n+1];
        int cheap_price=items[0][1];
        for(int i=0;i<n;i++){
            freq[items[i][0]]++;
            cheap_price=Math.min(cheap_price,items[i][1]);
        }
        int freqSum[]=new int[n+1];
        for(int f=1;f<=n;f++){ // O(nlogn)
            for(int k=f;k<=n;k+=f){
                freqSum[f]+=freq[k];
            }
        }
        List<int[]> list=new ArrayList<>();
        for(int[] p:items){
            int count=freqSum[p[0]]-1;
            if(count>0 && p[1]<2L*cheap_price){
                list.add(new int[]{p[1],count});
            }
        }
        Collections.sort(list,(a,b)->Integer.compare(a[0],b[0]));
        int ans=0;
        for(int[] item:list){
            int price=item[0];
            int count=item[1];
            int take=Math.min(count,budget/price);
            budget-=take*price;
            ans+=take*2;
        }
        ans+=(budget/cheap_price);
        return ans;
    }
}