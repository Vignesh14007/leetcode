class Solution {
    int factorial(int n) {
        // code here
        int i=1,f=1;
        while(i<=n){
            f=f*i;
            i++;
        }
        return f;
    }
}
