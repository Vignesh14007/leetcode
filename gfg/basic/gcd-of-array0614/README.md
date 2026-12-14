# GCD of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array  **arr[]**  consisting of positive integers, find the GCD of all the elements in the array.

 **Examples:** 

```
Input: arr = [1, 2, 3]
Output: 1
Explanation: GCD of 1, 2 and 3 is 1.
```

```
Input: arr = [2, 4, 6, 8]
Output: 2
Explanation: GCD of all the numbers is 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:32:15.742Z  

```java
class Solution {
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    
    public int gcd(int[] arr) {
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);

            if (result == 1) {
                return 1;
            }
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/gcd-of-array0614/1)