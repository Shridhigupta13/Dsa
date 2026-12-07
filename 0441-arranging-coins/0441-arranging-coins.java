
class Solution {
    public long sqrt(long n) {
        long lo = 1;
        long hi = n;

        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;

            if (mid <= n / mid) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return hi;
    }

    public int arrangeCoins(int n) {
        long m = 8L * n + 1;
        return (int) ((sqrt(m) - 1) / 2);
    }
}
