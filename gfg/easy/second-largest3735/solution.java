class Solution {
    public int getSecondLargest(int[] arr) {
    //     int n = arr.length;
    //     int max = arr[0];

    //     for (int i = 0; i < n; i++) {
    //         if (arr[i] > max) {
    //             max = arr[i];
    //         }
    //     }

    //     int[] brr = new int[n - 1];
    //     int j = 0;

    //     for (int i = 0; i < n; i++) {
    //         if (arr[i] != max) {
    //             brr[j] = arr[i];
    //             j++;
    //         }
    //     }

    //     if (j == 0) return -1;

    //     int max2 = brr[0];

    //     for (int i = 1; i < j; i++) {
    //         if (brr[i] > max2) {
    //             max2 = brr[i];
    //         }
    //     }

    //     return max2;
    // }
    int large=-1;
    int second =-1;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>large){
            second =large;
            large = arr[i];
        }
        else if(arr[i] > second && arr[i]!=large){
            second = arr[i];
        }
    }
    return second;
    }
}