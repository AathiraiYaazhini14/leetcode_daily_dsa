class Solution {
    public void build(List<String> ans,String curr, int ob, int cb){
        if(ob==0 && cb==0){
            ans.add(curr);
            return;
        }
        if(ob>0){
            build(ans,curr+"(",ob-1,cb);
        }
        if(ob<cb){
            build(ans,curr+")",ob,cb-1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        build(ans,"",n,n);
        return ans;
    }
}