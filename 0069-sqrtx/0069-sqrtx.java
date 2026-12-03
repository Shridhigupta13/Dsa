
class Solution {
    public int mySqrt(int x) {
        if(x<2) return x;
        int lo = 1;
        int hi = x - 1;
        int ans = 1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (mid <=x/ mid) {
                ans = mid;
                lo = mid + 1;
            }
            else{
                hi = mid -1;
            }
        }
        return ans ;
    }
}
