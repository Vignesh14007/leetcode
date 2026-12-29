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

**Language:** C  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T06:25:36.619Z  

```c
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/second-largest3735/1)