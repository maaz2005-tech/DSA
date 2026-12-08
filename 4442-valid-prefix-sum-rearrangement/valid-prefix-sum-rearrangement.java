class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n=nums.length;
        int arr[]=nums.clone();
        Arrays.sort(arr);
        int i=0,j=n-1;
        long pref=0L;
        while(i<n){
            pref+=arr[i];
            if(pref==k){
                if(arr[j]==arr[i]) {
                    if(arr[i]==arr[0] || i==n-1) return new int[0];
                    int temp=arr[0];
                    arr[0]=arr[j];
                    arr[j]=temp;
                    return arr;
                }
                pref-=arr[i];
                pref+=arr[j];
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                return arr;
            }
            i++;
        }
        return arr;
    }
}