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
