class Solution {
    public boolean check(int[] nums, int d, int mid){
        int sum = 0;
        int ans = 1;
        for(int i = 0 ; i < nums.length; i++){
            sum+=nums[i];
            if(sum>mid){
                sum = nums[i];
                ans+=1;
                if(ans>d) return false;
            }
        }
        return true;
    }
    public int shipWithinDays(int[] nums, int d) {
        int lo = nums[0];
        int hi = 0;
        for(int i = 0 ;i <nums.length;i++){
            if(nums[i]>lo)lo = nums[i];
            hi+=nums[i];
        }
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(check(nums,d,mid)){
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }
        return lo;
    }
}