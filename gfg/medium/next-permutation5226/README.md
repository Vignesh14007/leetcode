# Next Permutation

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers **arr[]** representing a permutation, implement the next permutation that rearranges the numbers into the lexicographically smallest greater (or next) permutation.

If no next permutation exists, rearrange the numbers into the lowest possible order (i.e., sorted in ascending order). 

 **Examples:** 

```
Input: arr[] = [2, 4, 1, 7, 5, 0]
Output: [2, 4, 5, 0, 1, 7]
Explanation: The next permutation of the given array is [2, 4, 5, 0, 1, 7].
``` ```
Input: arr[] = [3, 2, 1]
Output: [1, 2, 3]
Explanation: As arr[] is the last permutation, the next permutation is the lowest one.

``` ```
Input: arr[] = [3, 4, 2, 5, 1]
Output: [3, 4, 5, 1, 2]
Explanation: The next permutation of the given array is [3, 4, 5, 1, 2].
```

## Solution

**Language:** Java  
**Runtime:** 2.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T11:53:45.563Z  

```java
    class Solution {
        void nextPermutation(int[] arr) {
            // code here
            int n=arr.length;
            int i=n-2;
            while(i>=0 && arr[i]>=arr[i+1]){
                i--;
            }
            if(i>=0){
                int j=n-1;
                while(arr[j]<=arr[i]){
                    j--;
                }
                swap(arr,i,j);
            }
            reverse(arr,i+1,n-1);
        }
        private void swap(int[] nums,int i,int j){
            int t=nums[i];
            nums[i]=nums[j];
            nums[j]=t;
        }
        
        private void reverse(int[] nums,int s,int e){
            while(s<e){swap(nums,s,e); s++; e--;}
        }
    }
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/next-permutation5226/1)