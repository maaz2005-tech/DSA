class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n=nums.length;
        int arr[]=nums.clone();
        long total=0L;
        for(int i=0;i<n;i++) total+=nums[i];
        if(total==k) return new int[0];
        Arrays.sort(arr);
        int i=0,j=n-1;
        long pref=0L;
        while(i<n){
            pref+=arr[i];
            // System.out.println(pref);
            if(pref==k){
                if(arr[j]==arr[i]) {
                    if(arr[i]==arr[0]) return new int[0];
                    int temp=arr[0];
                    arr[0]=arr[j];
                    arr[j]=temp;
                    return arr;
                }
                pref-=arr[i];
                pref+=arr[j];
                // System.out.println("run");
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            i++;
        }
        return arr;
    }
}