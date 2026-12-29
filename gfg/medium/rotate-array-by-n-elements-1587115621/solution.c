void rotateArr(int arr[], int n, int d) {
    // code here
    d=d%n;
    
    reverse(arr,0,d-1);
    reverse(arr,d,n-1);
    reverse(arr,0,n-1);
}
void reverse(int brr[],int s,int e){
    while(s<e){
        int t=brr[s];
        brr[s]=brr[e];
        brr[e]=t;
        s++;
        e--;
    }
}