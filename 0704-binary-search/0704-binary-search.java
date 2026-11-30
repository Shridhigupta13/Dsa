class Solution {
    public int binary(int lo, int hi, int tar, int[] nums){
        if(lo > hi) return -1;
        int mid = (lo + hi)/2;
        if(nums[mid] < tar) return binary(mid+1,hi,tar,nums);
        else if(nums[mid] > tar) return binary(lo,mid-1,tar,nums);
        else if(nums[mid] == tar) return mid;
        return -1;
    }
    public int search(int[] nums, int target) {
        return binary(0,nums.length-1,target,nums);
    }
}