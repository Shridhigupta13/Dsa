class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k + count) {
                count++;
            }
        }

        return k + count;
    }
}