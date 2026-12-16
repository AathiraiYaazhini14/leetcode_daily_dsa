class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer,Integer> mp = new HashMap<>();
        int n = nums2.length;
        int[] ans = new int[nums1.length];
        for(int i = n-1 ; i>= 0 ;i--){
            while(!st.isEmpty() && nums2[i]>=st.peek()){
                st.pop();
            }
            if(!st.isEmpty()){
                mp.put(nums2[i], st.peek());
            }
            else{
                mp.put(nums2[i],-1);
            }
            st.push(nums2[i]);
        }
        int k = 0;
        for(int j = 0 ; j < nums1.length ; j++){
            if(mp.containsKey(nums1[j])){
                ans[k++] = mp.get(nums1[j]);
            }
        }
        return ans;
    }
}