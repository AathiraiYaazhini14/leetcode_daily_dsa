class Solution {
    public double cal(double x, long n){
        if(n==0){
            return 1;
        }
        if(n%2==0){
            return cal(x*x,n/2);
        }
        return x*cal(x,n-1);
    }
    public double myPow(double x, int n) {
        long power = n;
        if(power<0){
            return 1/cal(x,-power);
        }
        return cal(x,power);
    }
}