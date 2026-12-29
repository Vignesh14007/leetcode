
void reverse(int arr[], int s, int e) {
    while (s < e) {
        int t = arr[s];
        arr[s] = arr[e];
        arr[e] = t;
        s++;
        e--;
    }
}
void rotate(int* nums, int numsSize, int k) {
    k = k % numsSize;

    reverse(nums, 0, numsSize -1);
    reverse(nums, 0, k- 1);
    reverse(nums, k, numsSize - 1);
}
