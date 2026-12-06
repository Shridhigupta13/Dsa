class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        if(nums[0] != nums[1]) return nums[0];
        if(nums[n-1] != nums[n-2]) return nums[n-1]; 

        int lo = 0;
        int hi = n-1;
         while( lo<=hi ){
            int mid = lo +(hi-lo)/2;
            if(nums[mid] != nums[mid+1] && nums[mid] != nums[mid-1])  return nums[mid];
            int first =mid;
            int second =mid;
            if(nums[mid-1] == nums[mid]) first = mid -1;
            else second = mid+1;

            int leftcount = first - lo;
            int secondcount = hi - second;
            if(leftcount %2 == 0){
                lo = second +1;
            } else{
            hi = first -1;
            } 
        }
        return -1;
    }
}