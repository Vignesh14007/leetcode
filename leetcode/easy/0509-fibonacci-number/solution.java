class Solution {
    public int fib(int n) {
        if (n==0) return 0;
        if (n==1) return 1;
        int a=0,b=1,c;
        for(int i=2;i<=n;i++){
            c=a+b;
            a=b;
            b=c;
        }
        return b; //TC=O(n),SC=O(1)
        // return fib(n-1) + fib(n-2); // o(2^n)
    }
}