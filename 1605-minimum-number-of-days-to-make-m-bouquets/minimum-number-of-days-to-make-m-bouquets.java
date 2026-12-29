class Solution {
    public boolean check(int[] nums,int mid, int m, int k){
        int ans = 0;
        int cnt = 0;
        for(int i = 0; i<nums.length;i++){
            if(nums[i]<=mid){
                cnt++;
            }
            else{
                ans+=cnt/k;
                cnt = 0;
            }
        }
        ans+=cnt/k;
        if(ans>=m) return true;
        return false;
    }
    public int minDays(int[] nums, int m, int k) {
        if((long)m*k>nums.length)return -1;
        int lo = nums[0];
        int hi = nums[0];
        for(int i = 0 ; i < nums.length ;i++){
            if(lo>nums[i]) lo = nums[i];
            if(hi<nums[i]) hi = nums[i];
        }
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(check(nums,mid,m,k)){
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return lo;
    }
}