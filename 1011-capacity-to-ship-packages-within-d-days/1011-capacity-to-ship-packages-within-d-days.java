class Solution {
    public boolean isValid(int[] arr,int cap,int days){
        int countDays=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(sum+arr[i]<=cap){
                sum+=arr[i];
            }else{
                countDays++;
                sum=arr[i];
            }
            if(countDays> days) return false;
        }
        return true;
    }
    public int shipWithinDays(int[] weights, int days) {
        int st=0;
        int end=0;
        for(int ele : weights){
            st=Math.max(st,ele);
            end+=ele;
        }
        int ans=0;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(isValid(weights,mid,days)){
                ans=mid;
                end=mid-1;
            }else st=mid+1;
        }
        return ans;
    }
}