# Convert Celsius To Fahrenheit

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a temperature in celsius  **c**. You need to convert the given temperature into Fahrenheit.

 **Note:**  The driver code handles precision and prints the result rounded up to 2 decimal places.

 **Examples:** 

```
Input: c = 32
Output: 89.6
Explanation: Using the conversion formula of celsius to farhenheit, it can be calculated that, for 32 degree celsius, the temperature in Fahrenheit = 89.6
```

```
Input: c = 50
Output: 122
Explanation: Using the conversion formula of celsius to farhenheit, it can be calculated that, for 50 degree C, the temperature in Fahrenheit = 122.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:02:36.844Z  

```java
class Solution {
    public double cToF(int c) {
        // code here
        return (c*9.0/5.0)+32;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-celsius-to-fahrenheit/1)