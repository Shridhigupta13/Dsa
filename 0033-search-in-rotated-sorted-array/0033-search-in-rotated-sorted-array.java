class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo =0;
        int hi =n-1;
        while( lo<=hi ){
            int mid =lo+(hi-lo)/2;
            if(nums[mid] == target){
                return mid;
            }
            //check lefthalf sorted 
            if(nums[lo] <= nums[mid]){
                if(nums[lo] <= target  && target <= nums[mid]){
                    hi = mid -1;
                }else{
                    lo = mid + 1;
                }
            }
            //check righthalf sorted
            if(nums[mid] <= nums[hi]){
                if(nums[mid] <= target  && target <= nums[hi]){
                   lo = mid +1;
                }else{
                    hi = mid -1;
            }
        }
    }
    return -1;
    }
}