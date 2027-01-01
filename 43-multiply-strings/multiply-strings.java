class Solution {
    public String multiply(String num1, String num2) {
        int n=num1.length(),m=num2.length();
        int arr[]=new int[n+m];
        int i=n-1;
        while(i>=0){
            int a=num1.charAt(i)-'0';
            int carry=0;
            for(int j=m-1;j>=0;j--){
                int b=num2.charAt(j)-'0';
                int index=m+n-(m-j-1)-(n-i-1)-1;
                arr[index]+=(a*b+carry);
                carry=arr[index]/10;
                arr[index]%=10;
            }
            int index=n-(n-i-1)-1;
            if(carry>0) arr[index]=carry;
            i--;
        }
        StringBuilder sb=new StringBuilder();
        i=0;
        while(arr[i]==0 && i<m+n-1) i++;
        for(;i<n+m;i++){
            sb.append(String.valueOf(arr[i]));
        }
        return sb.toString();
    }
}