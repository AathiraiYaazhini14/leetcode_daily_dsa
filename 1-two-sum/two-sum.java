class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[] = new int[2];
        int req=0;
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            req=target-nums[i];
            if(mp.containsKey(req)){
                ans[0]=i;
                ans[1]=mp.get(req);
                break;
            }
            mp.put(nums[i],i);
        }
        return ans;
    }
}