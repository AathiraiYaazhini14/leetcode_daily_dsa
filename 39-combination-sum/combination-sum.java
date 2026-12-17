class Solution {
    private void solve(int i, int[] arr,List<List<Integer>>ans, List<Integer> curr, int tar){
        if(tar==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==arr.length){
            return;
        }
        if(arr[i]<=tar){
            curr.add(arr[i]);
            solve(i,arr,ans,curr,tar-arr[i]);
            curr.remove(curr.size()-1);
        }
        solve(i+1,arr,ans,curr,tar);
    }
    public List<List<Integer>> combinationSum(int[] can, int tar) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0,can,ans,curr,tar);
        return ans;
    }
}