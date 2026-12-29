int getSecondLargest(int *arr, int n) {
    // code here
    int l=-1;
    int s=-1;
    for(int i=0;i<n;i++){
        if(arr[i]>l){
            s=l;
            l=arr[i];
        }else if(arr[i]>s && arr[i]!=l){
            s=arr[i];
        }
        
    }
    return s;
}
