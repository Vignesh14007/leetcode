# Second Largest

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of positive integers **arr[]**, return the second largest element from the array. If the second largest element doesn't exist then return -1 **.** 

 **Note:** The second largest element should not be equal to the largest element.

 **Examples:** 

```
Input: arr[] = [12, 35, 1, 10, 34, 1]
Output: 34
Explanation: The largest element of the array is 35 and the second largest element is 34.
``` ```
Input: arr[] = [10, 5, 10]
Output: 5
Explanation: The largest element of the array is 10 and the second largest element is 5.
``` ```
Input: arr[] = [10, 10, 10]
Output: -1
Explanation: The largest element of the array is 10 and the second largest element does not exist.
```

## Solution

**Language:** Java  
**Runtime:** 0.95 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T04:15:09.975Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/second-largest3735/1)