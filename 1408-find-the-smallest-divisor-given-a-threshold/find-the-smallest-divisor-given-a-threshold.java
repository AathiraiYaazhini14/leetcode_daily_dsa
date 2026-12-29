class Solution {
    public int smallestDivisor(int[] nums, int t) {
        int lo = 1;
        int hi = nums[0];
        for(int i = 0 ; i < nums.length; i++){
            if(hi<nums[i]) hi = nums[i];
        }
        while(lo<=hi){
            int mid = lo+(hi - lo)/2;
            long ans = 0;
            for(int i = 0; i<nums.length;i++){
                ans+=(nums[i] + mid-1)/mid;
            }
            if(ans<=t){
                hi = mid-1;
            }
            else{
                lo = mid + 1;
            }
        }
        return lo;
    }
}