class Solution {
    public int[] findpse(int[] nums){
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i< n ;i++){
            while(!st.isEmpty() && nums[i]<=nums[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int[] findnse(int[] nums){
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans,n);
        Stack<Integer> st = new Stack<>();
        for(int i = n-1 ; i>= 0 ;i--){
            while(!st.isEmpty() && nums[i]<nums[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int[] findpge(int[] nums){
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i<n ;i++){
            while(!st.isEmpty() && nums[i]>=nums[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int[] findnge(int[] nums){
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans,n);
        Stack<Integer> st = new Stack<>();
        for(int i = n-1 ; i>= 0 ;i--){
            while(!st.isEmpty() && nums[i]>nums[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public long subMin(int[] nums){
        int[] nse = findnse(nums);
        int[] pse = findpse(nums);
        long sum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            long left = i - pse[i];
            long right = nse[i] - i;
            long val = left * right;
            long ans = val * nums[i];
            sum+=ans;
        }
        return sum;
    }
    public long subMax(int[] nums){
        int[] nge = findnge(nums);
        int[] pge = findpge(nums);
        long sum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            long left = i - pge[i];
            long right = nge[i] - i;
            long val = left * right;
            long ans = val * nums[i];
            sum+=ans;
        }
        return sum;
    }
    public long subArrayRanges(int[] nums) {
        return subMax(nums) - subMin(nums);
    }
}