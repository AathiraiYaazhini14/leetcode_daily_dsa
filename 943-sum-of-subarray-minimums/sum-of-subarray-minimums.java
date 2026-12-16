class Solution {
    public int[] findpse(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        Arrays.fill(ans,-1);
        for(int i = 0 ; i<n ;i++){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int[] findnse(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        Arrays.fill(ans,n);
        for(int i = n-1 ; i>=0 ;i--){
            while(!st.isEmpty() && arr[i]<arr[st.peek()]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long mod = 1000000007L;
        int[] pse = findpse(arr);
        int[] nse = findnse(arr);
        long ans = 0;
        for(int i = 0 ; i<n ;i++){
            long left = i - pse[i];
            long right = nse[i] - i;
            long cont = (arr[i] * left)%mod;
            cont = (cont*right)%mod;
            ans = (ans + cont)%mod;
        }
        return (int)ans;
    }
}