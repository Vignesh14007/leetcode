# Max Circular Subarray Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a circular array **arr[]**, find the maximum possible sum of a non-empty contiguous subarray.

In a circular array, a subarray can either be a normal contiguous subarray or wrap around from the end of the array to the beginning.

Return the maximum subarray sum considering both cases.

 **Examples:** 

```
Input: arr[] = [8, -8, 9, -9, 10, -11, 12]
Output: 22
Explanation: The maximum-sum circular subarray is [12, 8, -8, 9, -9, 10]. It wraps around from the last element to the beginning of the array. Its sum is 12 + 8 - 8 + 9 - 9 + 10 = 22.
``` ```
Input: arr[] = [10, -3, -4, 7, 6, 5, -4, -1]
Output: 23
Explanation: Maximum sum of the circular subarray is 23. The subarray is [7, 6, 5, -4, -1, 10].

``` ```
Input: arr[] = [5, -2, 3, 4]
Output: 12
Explanation: The circular subarray [3, 4, 5] gives the maximum sum of 12.
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:15:29.202Z  

```java
class Solution {
    public int maxCircularSum(int arr[]) {
        int totalSum = 0;
        int maxSum = arr[0], currentMax = 0;
        int minSum = arr[0], currentMin = 0;

        for (int num : arr) {
            currentMax = Math.max(num, currentMax + num);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(num, currentMin + num);
            minSum = Math.min(minSum, currentMin);

            totalSum += num;
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-circular-subarray-sum-1587115620/1)